package io.grpc;

import androidx.credentials.exceptions.publickeycredential.DomExceptionUtils;
import com.google.android.gms.actions.SearchIntents;
import com.google.common.base.Ascii;
import com.google.common.base.Preconditions;
import com.google.common.base.VerifyException;
import com.google.common.collect.ImmutableList;
import com.google.common.net.InetAddresses;
import java.net.InetAddress;
import java.net.URISyntaxException;
import java.nio.ByteBuffer;
import java.nio.CharBuffer;
import java.nio.charset.CharacterCodingException;
import java.nio.charset.CodingErrorAction;
import java.nio.charset.MalformedInputException;
import java.nio.charset.StandardCharsets;
import java.util.BitSet;
import java.util.List;
import java.util.Locale;
import java.util.Objects;
import javax.annotation.Nullable;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* JADX INFO: loaded from: classes6.dex */
public final class Uri {
    static final BitSet fragmentChars;
    private static final char[] hexDigitsByVal;
    static final BitSet queryChars;

    @Nullable
    private final String fragment;

    @Nullable
    private final String host;
    private final String path;

    @Nullable
    private final String port;

    @Nullable
    private final String query;
    private final String scheme;

    @Nullable
    private final String userInfo;
    static final BitSet digitChars = BitSet.valueOf(new long[]{287948901175001088L});
    static final BitSet alphaChars = BitSet.valueOf(new long[]{0, 576460743847706622L});
    static final BitSet schemeChars = BitSet.valueOf(new long[]{288063250384289792L, 576460743847706622L});
    static final BitSet unreservedChars = BitSet.valueOf(new long[]{288054454291267584L, 5188146764422578174L});
    static final BitSet genDelimsChars = BitSet.valueOf(new long[]{-8935000888854970368L, 671088641});
    static final BitSet subDelimsChars = BitSet.valueOf(new long[]{2882338748320710656L});
    static final BitSet reservedChars = BitSet.valueOf(new long[]{-6052662140534259712L, 671088641});
    static final BitSet regNameChars = BitSet.valueOf(new long[]{3170393202611978240L, 5188146764422578174L});
    static final BitSet userInfoChars = BitSet.valueOf(new long[]{3458623578763689984L, 5188146764422578174L});
    static final BitSet pChars = BitSet.valueOf(new long[]{3458623578763689984L, 5188146764422578175L});
    static final BitSet pCharsAndSlash = BitSet.valueOf(new long[]{3458764316252045312L, 5188146764422578175L});

    private Uri(Builder builder) {
        this.scheme = (String) Preconditions.checkNotNull(builder.scheme, "scheme");
        this.userInfo = builder.userInfo;
        this.host = builder.host;
        this.port = builder.port;
        String str = builder.path;
        this.path = str;
        this.query = builder.query;
        this.fragment = builder.fragment;
        if (hasAuthority()) {
            if (!str.isEmpty() && !str.startsWith(DomExceptionUtils.SEPARATOR)) {
                throw new IllegalArgumentException("Has authority -- Non-empty path must start with '/'");
            }
        } else if (str.startsWith("//")) {
            throw new IllegalArgumentException("No authority -- Path cannot start with '//'");
        }
    }

    public static Uri parse(String str) throws URISyntaxException {
        try {
            return create(str);
        } catch (IllegalArgumentException e) {
            throw new URISyntaxException(str, e.getMessage());
        }
    }

    public static Uri create(String str) {
        Builder builder = new Builder();
        int length = str.length();
        int i = 0;
        while (true) {
            if (i < length) {
                char cCharAt = str.charAt(i);
                if (cCharAt == ':') {
                    break;
                }
                if (cCharAt != '/' && cCharAt != '?' && cCharAt != '#') {
                    i++;
                }
            }
            i = -1;
            break;
        }
        if (i < 0) {
            throw new IllegalArgumentException("Missing required scheme.");
        }
        builder.setRawScheme(str.substring(0, i));
        int i2 = i + 1;
        int i3 = i + 2;
        if (i3 < length && str.charAt(i2) == '/' && str.charAt(i3) == '/') {
            int i4 = i + 3;
            i2 = i4;
            while (i2 < length) {
                char cCharAt2 = str.charAt(i2);
                if (cCharAt2 == '/' || cCharAt2 == '?' || cCharAt2 == '#') {
                    break;
                }
                i2++;
            }
            builder.setRawAuthority(str.substring(i4, i2));
        }
        int i5 = i2;
        while (i5 < length) {
            char cCharAt3 = str.charAt(i5);
            if (cCharAt3 == '?' || cCharAt3 == '#') {
                break;
            }
            i5++;
        }
        builder.setRawPath(str.substring(i2, i5));
        if (i5 < length && str.charAt(i5) == '?') {
            int i6 = i5 + 1;
            int i7 = i6;
            while (i7 < length && str.charAt(i7) != '#') {
                i7++;
            }
            builder.setRawQuery(str.substring(i6, i7));
            i5 = i7;
        }
        if (i5 < length && str.charAt(i5) == '#') {
            builder.setRawFragment(str.substring(i5 + 1));
        }
        return builder.build();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int findPortStartColon(String str, int i) {
        for (int length = str.length() - 1; length >= i; length--) {
            char cCharAt = str.charAt(length);
            if (cCharAt == ':') {
                return length;
            }
            if (cCharAt == ']' || !digitChars.get(cCharAt)) {
                return -1;
            }
        }
        return -1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void parseAssumedUtf8PathIntoSegments(String str, ImmutableList.Builder<String> builder) {
        String strSubstring;
        int length;
        int iStartsWith = str.startsWith(DomExceptionUtils.SEPARATOR);
        while (iStartsWith < str.length()) {
            int iIndexOf = str.indexOf(47, iStartsWith);
            if (iIndexOf >= 0) {
                strSubstring = str.substring(iStartsWith, iIndexOf);
                length = iIndexOf + 1;
            } else {
                strSubstring = str.substring(iStartsWith);
                length = str.length();
            }
            if (builder != null) {
                builder.add(percentDecodeAssumedUtf8(strSubstring));
            } else {
                checkPercentEncodedArg(strSubstring, "path segment", pChars);
            }
            iStartsWith = length;
        }
        if (!str.endsWith(DomExceptionUtils.SEPARATOR) || builder == null) {
            return;
        }
        builder.add("");
    }

    public String getScheme() {
        return this.scheme;
    }

    @Nullable
    public String getAuthority() {
        return percentDecodeAssumedUtf8(getRawAuthority());
    }

    private boolean hasAuthority() {
        return this.host != null;
    }

    @Nullable
    public String getRawAuthority() {
        if (!hasAuthority()) {
            return null;
        }
        StringBuilder sb = new StringBuilder();
        appendAuthority(sb);
        return sb.toString();
    }

    private void appendAuthority(StringBuilder sb) {
        String str = this.userInfo;
        if (str != null) {
            sb.append(str).append('@');
        }
        String str2 = this.host;
        if (str2 != null) {
            sb.append(str2);
        }
        if (this.port != null) {
            sb.append(AbstractJsonLexerKt.COLON).append(this.port);
        }
    }

    @Nullable
    public String getUserInfo() {
        return percentDecodeAssumedUtf8(this.userInfo);
    }

    @Nullable
    public String getRawUserInfo() {
        return this.userInfo;
    }

    @Nullable
    public String getHost() {
        return percentDecodeAssumedUtf8(this.host);
    }

    @Nullable
    public String getRawHost() {
        return this.host;
    }

    public int getPort() {
        String str = this.port;
        if (str == null || str.isEmpty()) {
            return -1;
        }
        return Integer.parseInt(this.port);
    }

    @Nullable
    public String getRawPort() {
        return this.port;
    }

    public String getPath() {
        return percentDecodeAssumedUtf8(this.path);
    }

    public List<String> getPathSegments() {
        ImmutableList.Builder builder = ImmutableList.builder();
        parseAssumedUtf8PathIntoSegments(this.path, builder);
        return builder.build();
    }

    public boolean isPathRootless() {
        return (this.path.isEmpty() || this.path.startsWith(DomExceptionUtils.SEPARATOR)) ? false : true;
    }

    public boolean isPathAbsolute() {
        return this.path.startsWith(DomExceptionUtils.SEPARATOR);
    }

    public String getRawPath() {
        return this.path;
    }

    @Nullable
    public String getRawQuery() {
        return this.query;
    }

    @Nullable
    public String getFragment() {
        return percentDecodeAssumedUtf8(this.fragment);
    }

    @Nullable
    public String getRawFragment() {
        return this.fragment;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(this.scheme).append(AbstractJsonLexerKt.COLON);
        if (hasAuthority()) {
            sb.append("//");
            appendAuthority(sb);
        }
        sb.append(this.path);
        if (this.query != null) {
            sb.append('?').append(this.query);
        }
        if (this.fragment != null) {
            sb.append('#').append(this.fragment);
        }
        return sb.toString();
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof Uri)) {
            return false;
        }
        Uri uri = (Uri) obj;
        return Objects.equals(this.scheme, uri.scheme) && Objects.equals(this.userInfo, uri.userInfo) && Objects.equals(this.host, uri.host) && Objects.equals(this.port, uri.port) && Objects.equals(this.path, uri.path) && Objects.equals(this.query, uri.query) && Objects.equals(this.fragment, uri.fragment);
    }

    public int hashCode() {
        return Objects.hash(this.scheme, this.userInfo, this.host, this.port, this.path, this.query, this.fragment);
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    public static Builder newBuilder() {
        return new Builder();
    }

    public static final class Builder {
        private String fragment;
        private String host;
        private String path;
        private String port;
        private String query;
        private String scheme;
        private String userInfo;

        private Builder() {
            this.path = "";
        }

        Builder(Uri uri) {
            this.path = "";
            this.scheme = uri.scheme;
            this.userInfo = uri.userInfo;
            this.host = uri.host;
            this.port = uri.port;
            this.path = uri.path;
            this.query = uri.query;
            this.fragment = uri.fragment;
        }

        public Builder setScheme(String str) {
            return setRawScheme(str.toLowerCase(Locale.ROOT));
        }

        Builder setRawScheme(String str) {
            if (!str.isEmpty()) {
                if (Uri.alphaChars.get(str.charAt(0))) {
                    for (int i = 0; i < str.length(); i++) {
                        if (!Uri.schemeChars.get(str.charAt(i))) {
                            throw new IllegalArgumentException("Invalid character in scheme at index " + i);
                        }
                    }
                    this.scheme = str;
                    return this;
                }
            }
            throw new IllegalArgumentException("Scheme must start with an alphabetic char");
        }

        public Builder setPath(String str) {
            Preconditions.checkArgument(str != null, "Path can be empty but not null");
            this.path = Uri.percentEncode(str, Uri.pCharsAndSlash);
            return this;
        }

        public Builder setRawPath(String str) {
            Preconditions.checkArgument(str != null, "Path can be empty but not null");
            Uri.parseAssumedUtf8PathIntoSegments(str, null);
            this.path = str;
            return this;
        }

        public Builder setRawQuery(@Nullable String str) {
            if (str != null) {
                Uri.checkPercentEncodedArg(str, SearchIntents.EXTRA_QUERY, Uri.queryChars);
            }
            this.query = str;
            return this;
        }

        public Builder setFragment(@Nullable String str) {
            this.fragment = Uri.percentEncode(str, Uri.fragmentChars);
            return this;
        }

        public Builder setRawFragment(@Nullable String str) {
            if (str != null) {
                Uri.checkPercentEncodedArg(str, "fragment", Uri.fragmentChars);
            }
            this.fragment = str;
            return this;
        }

        public Builder setUserInfo(@Nullable String str) {
            this.userInfo = Uri.percentEncode(str, Uri.userInfoChars);
            return this;
        }

        Builder setRawUserInfo(String str) {
            Uri.checkPercentEncodedArg(str, "userInfo", Uri.userInfoChars);
            this.userInfo = str;
            return this;
        }

        public Builder setHost(@Nullable String str) {
            if (str != null) {
                str = Uri.percentEncode(str.toLowerCase(Locale.ROOT), Uri.regNameChars);
            }
            this.host = str;
            return this;
        }

        public Builder setHost(@Nullable InetAddress inetAddress) {
            this.host = inetAddress != null ? toUriString(inetAddress) : null;
            return this;
        }

        private static String toUriString(InetAddress inetAddress) {
            String uriString = InetAddresses.toUriString(inetAddress);
            int iIndexOf = uriString.indexOf(37);
            if (iIndexOf < 0) {
                return uriString;
            }
            return uriString.substring(0, iIndexOf) + Uri.percentEncode(uriString.substring(iIndexOf, uriString.length() - 1), Uri.unreservedChars) + "]";
        }

        Builder setRawHost(String str) {
            int iIndexOf;
            if (str.startsWith("[") && str.endsWith("]") && (iIndexOf = str.indexOf(37)) > 0) {
                Uri.checkPercentEncodedArg(str.substring(iIndexOf, str.length() - 1), "scope", Uri.unreservedChars);
            }
            if (!InetAddresses.isUriInetAddress(str)) {
                Uri.checkPercentEncodedArg(str, "host", Uri.regNameChars);
            }
            this.host = str;
            return this;
        }

        public Builder setPort(int i) {
            this.port = i < 0 ? null : Integer.toString(i);
            return this;
        }

        Builder setRawPort(String str) {
            if (str != null && !str.isEmpty()) {
                try {
                    Integer.parseInt(str);
                } catch (NumberFormatException e) {
                    throw new IllegalArgumentException("Invalid port", e);
                }
            }
            this.port = str;
            return this;
        }

        public Builder setRawAuthority(@Nullable String str) {
            if (str == null) {
                setUserInfo(null);
                setHost((String) null);
                setPort(-1);
                return this;
            }
            int iIndexOf = str.indexOf(64);
            if (iIndexOf >= 0) {
                setRawUserInfo(str.substring(0, iIndexOf));
            } else {
                setUserInfo(null);
            }
            int i = iIndexOf >= 0 ? iIndexOf + 1 : 0;
            int iFindPortStartColon = Uri.findPortStartColon(str, i);
            if (iFindPortStartColon < 0) {
                setRawHost(str.substring(i));
                setPort(-1);
                return this;
            }
            setRawHost(str.substring(i, iFindPortStartColon));
            setRawPort(str.substring(iFindPortStartColon + 1));
            return this;
        }

        public Uri build() {
            Preconditions.checkState(this.scheme != null, "Missing required scheme.");
            if (this.host == null) {
                Preconditions.checkState(this.port == null, "Cannot set port without host.");
                Preconditions.checkState(this.userInfo == null, "Cannot set userInfo without host.");
            }
            return new Uri(this);
        }
    }

    public static ByteBuffer percentDecode(CharSequence charSequence) {
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(charSequence.length());
        percentDecode(charSequence, "input", null, byteBufferAllocate);
        byteBufferAllocate.flip();
        return byteBufferAllocate;
    }

    private static void percentDecode(CharSequence charSequence, String str, BitSet bitSet, ByteBuffer byteBuffer) {
        int i = 0;
        while (i < charSequence.length()) {
            char cCharAt = charSequence.charAt(i);
            if (cCharAt == '%') {
                int i2 = i + 2;
                if (i2 >= charSequence.length()) {
                    throw new IllegalArgumentException("Invalid percent-encoding at index " + i + " of " + str + ": " + ((Object) charSequence));
                }
                int iDigit = Character.digit(charSequence.charAt(i + 1), 16);
                int iDigit2 = Character.digit(charSequence.charAt(i2), 16);
                if (iDigit == -1 || iDigit2 == -1) {
                    throw new IllegalArgumentException("Invalid hex digit in " + str + " at index " + i + " of: " + ((Object) charSequence));
                }
                if (byteBuffer != null) {
                    byteBuffer.put((byte) ((iDigit << 4) | iDigit2));
                }
                i = i2;
            } else {
                if (bitSet != null && !bitSet.get(cCharAt)) {
                    throw new IllegalArgumentException("Invalid character in " + str + " at index " + i);
                }
                if (byteBuffer != null) {
                    byteBuffer.put((byte) cCharAt);
                }
            }
            i++;
        }
    }

    @Nullable
    private static String percentDecodeAssumedUtf8(@Nullable String str) {
        if (str == null || str.indexOf(37) == -1) {
            return str;
        }
        try {
            return StandardCharsets.UTF_8.newDecoder().onMalformedInput(CodingErrorAction.REPLACE).onUnmappableCharacter(CodingErrorAction.REPLACE).decode(percentDecode(str)).toString();
        } catch (CharacterCodingException e) {
            throw new VerifyException(e);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Nullable
    public static String percentEncode(String str, BitSet bitSet) {
        if (str == null) {
            return null;
        }
        try {
            ByteBuffer byteBufferEncode = StandardCharsets.UTF_8.newEncoder().onMalformedInput(CodingErrorAction.REPORT).onUnmappableCharacter(CodingErrorAction.REPORT).encode(CharBuffer.wrap(str));
            StringBuilder sb = new StringBuilder();
            while (byteBufferEncode.hasRemaining()) {
                byte b = byteBufferEncode.get();
                int i = b & 255;
                if (bitSet.get(i)) {
                    sb.append((char) i);
                } else {
                    sb.append('%');
                    char[] cArr = hexDigitsByVal;
                    sb.append(cArr[(b & 240) >> 4]);
                    sb.append(cArr[b & Ascii.SI]);
                }
            }
            return sb.toString();
        } catch (MalformedInputException e) {
            throw new IllegalArgumentException("Malformed input", e);
        } catch (CharacterCodingException e2) {
            throw new VerifyException(e2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void checkPercentEncodedArg(String str, String str2, BitSet bitSet) {
        percentDecode(str, str2, bitSet, null);
    }

    static {
        BitSet bitSetValueOf = BitSet.valueOf(new long[]{-5764607720602730496L, 5188146764422578175L});
        queryChars = bitSetValueOf;
        fragmentChars = bitSetValueOf;
        hexDigitsByVal = "0123456789ABCDEF".toCharArray();
    }
}
