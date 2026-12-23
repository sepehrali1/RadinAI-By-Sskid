package com.google.thirdparty.publicsuffix;

import com.google.common.collect.ImmutableList;
import com.google.common.collect.UnmodifiableIterator;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
public final class PublicSuffixTrie {
    static final int CHILDREN_MASK = 2047;
    static final int EXACT_SHIFT = 14;
    static final int EXCLUSION_MASK = 1;
    static final int EXCLUSION_SHIFT = 11;
    static final int NODE_SIZE = 3;
    static final int TYPE_MASK = 3;
    static final int WILDCARD_SHIFT = 12;
    final CharSequence stringPool;
    final CharSequence trieData;

    private static boolean isExcludedMatch(int metadata) {
        return ((metadata >> 11) & 1) != 0;
    }

    PublicSuffixTrie(ImmutableList<CharSequence> trieDataChunks, ImmutableList<CharSequence> stringPoolChunks, int chunkShift) {
        this.trieData = new ChunksCharSequence(trieDataChunks, chunkShift);
        this.stringPool = new ChunksCharSequence(stringPoolChunks, chunkShift);
    }

    public int findSuffixIndex(List<String> labels) {
        return findSuffixIndex(labels, null);
    }

    public int findSuffixIndex(List<String> labels, PublicSuffixType desiredType) {
        int iFindChild = 0;
        int i = -1;
        for (int size = labels.size() - 1; size >= 0; size--) {
            int i2 = iFindChild * 3;
            iFindChild = findChild(this.trieData.charAt(i2 + 1), this.trieData.charAt(i2 + 2) & 2047, labels.get(size));
            if (iFindChild == -1) {
                break;
            }
            char cCharAt = this.trieData.charAt((iFindChild * 3) + 2);
            if (isExcludedMatch(cCharAt)) {
                i = size + 1;
            }
            if (matchesType(desiredType, getExactMatchType(cCharAt))) {
                i = size;
            }
            PublicSuffixType wildcardMatchType = getWildcardMatchType(cCharAt);
            if (size > 0 && matchesType(desiredType, wildcardMatchType)) {
                i = size - 1;
            }
        }
        return i;
    }

    private static boolean matchesType(PublicSuffixType desiredType, PublicSuffixType actualType) {
        if (actualType != null) {
            return desiredType == null || desiredType.equals(actualType);
        }
        return false;
    }

    private PublicSuffixType getExactMatchType(int metadata) {
        return getType((metadata >> 14) & 3);
    }

    private PublicSuffixType getWildcardMatchType(int metadata) {
        return getType((metadata >> 12) & 3);
    }

    private PublicSuffixType getType(int typeBits) {
        if (typeBits == 1) {
            return PublicSuffixType.REGISTRY;
        }
        if (typeBits == 2) {
            return PublicSuffixType.PRIVATE;
        }
        return null;
    }

    private int findChild(int firstChild, int numChildren, String label) {
        int i = (numChildren + firstChild) - 1;
        while (firstChild <= i) {
            int i2 = (firstChild + i) >>> 1;
            int iCompareLabel = compareLabel(label, this.trieData.charAt(i2 * 3));
            if (iCompareLabel < 0) {
                i = i2 - 1;
            } else {
                if (iCompareLabel <= 0) {
                    return i2;
                }
                firstChild = i2 + 1;
            }
        }
        return -1;
    }

    private int compareLabel(String label, int offset) {
        int length = label.length();
        char cCharAt = this.stringPool.charAt(offset);
        int iMin = Math.min((int) cCharAt, length);
        for (int i = 0; i < iMin; i++) {
            char cCharAt2 = label.charAt(i);
            char cCharAt3 = this.stringPool.charAt(offset + 1 + i);
            if (cCharAt2 != cCharAt3) {
                return cCharAt2 - cCharAt3;
            }
        }
        return length - cCharAt;
    }

    private static class ChunksCharSequence implements CharSequence {
        private final int chunkMask;
        private final int chunkShift;
        private final ImmutableList<CharSequence> chunks;
        private final int length;

        ChunksCharSequence(ImmutableList<CharSequence> chunks, int chunkShift) {
            this.chunks = chunks;
            this.chunkShift = chunkShift;
            this.chunkMask = (1 << chunkShift) - 1;
            UnmodifiableIterator<CharSequence> it = chunks.iterator();
            int length = 0;
            while (it.hasNext()) {
                length += it.next().length();
            }
            this.length = length;
        }

        @Override // java.lang.CharSequence
        public int length() {
            return this.length;
        }

        @Override // java.lang.CharSequence
        public char charAt(int index) {
            return this.chunks.get(index >> this.chunkShift).charAt(this.chunkMask & index);
        }

        @Override // java.lang.CharSequence
        public CharSequence subSequence(int start, int end) {
            throw new UnsupportedOperationException();
        }

        @Override // java.lang.CharSequence
        public String toString() {
            StringBuilder sb = new StringBuilder(this.length);
            UnmodifiableIterator<CharSequence> it = this.chunks.iterator();
            while (it.hasNext()) {
                sb.append(it.next());
            }
            return sb.toString();
        }
    }
}
