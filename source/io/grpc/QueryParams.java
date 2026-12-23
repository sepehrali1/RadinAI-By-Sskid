package io.grpc;

import com.google.common.base.Preconditions;
import com.google.common.base.Splitter;
import com.google.firebase.firestore.model.Values;
import java.io.UnsupportedEncodingException;
import java.net.URLDecoder;
import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import javax.annotation.Nullable;
import kotlin.text.Typography;

/* JADX INFO: loaded from: classes6.dex */
public final class QueryParams {
    private static final String UTF_8 = "UTF-8";
    private final List<Entry> entries = new ArrayList();

    public static QueryParams fromRawQuery(@Nullable String str) {
        QueryParams queryParams = new QueryParams();
        if (str != null) {
            for (String str2 : Splitter.on(Typography.amp).split(str)) {
                int iIndexOf = str2.indexOf(61);
                if (iIndexOf == -1) {
                    queryParams.entries.add(Entry.forRawLoneKey(str2));
                } else {
                    queryParams.entries.add(Entry.forRawKeyValue(str2.substring(0, iIndexOf), str2.substring(iIndexOf + 1)));
                }
            }
        }
        return queryParams;
    }

    public List<Entry> asList() {
        return this.entries;
    }

    @Nullable
    public String toRawQuery() {
        if (this.entries.isEmpty()) {
            return null;
        }
        StringBuilder sb = new StringBuilder();
        boolean z = true;
        for (Entry entry : this.entries) {
            if (!z) {
                sb.append(Typography.amp);
            }
            entry.appendToRawQueryStringBuilder(sb);
            z = false;
        }
        return sb.toString();
    }

    public String toString() {
        return this.entries.toString();
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof QueryParams) {
            return this.entries.equals(((QueryParams) obj).entries);
        }
        return false;
    }

    public int hashCode() {
        return this.entries.hashCode();
    }

    public static final class Entry {
        private final String key;
        private final String rawKey;

        @Nullable
        private final String rawValue;

        @Nullable
        private final String value;

        private Entry(String str, @Nullable String str2, String str3, @Nullable String str4) {
            this.rawKey = (String) Preconditions.checkNotNull(str, "rawKey");
            this.rawValue = str2;
            this.key = (String) Preconditions.checkNotNull(str3, "key");
            this.value = str4;
        }

        public String getKey() {
            return this.key;
        }

        @Nullable
        public String getValue() {
            return this.value;
        }

        public boolean hasValue() {
            return this.value != null;
        }

        public static Entry forKeyValue(String str, String str2) {
            Preconditions.checkNotNull(str, "key");
            Preconditions.checkNotNull(str2, Values.VECTOR_MAP_VECTORS_KEY);
            return new Entry(QueryParams.encode(str), QueryParams.encode(str2), str, str2);
        }

        public static Entry forLoneKey(String str) {
            Preconditions.checkNotNull(str, "key");
            return new Entry(QueryParams.encode(str), null, str, null);
        }

        static Entry forRawKeyValue(String str, String str2) {
            Preconditions.checkNotNull(str, "rawKey");
            Preconditions.checkNotNull(str2, "rawValue");
            return new Entry(str, str2, QueryParams.decode(str), QueryParams.decode(str2));
        }

        static Entry forRawLoneKey(String str) {
            Preconditions.checkNotNull(str, "rawKey");
            return new Entry(str, null, QueryParams.decode(str), null);
        }

        void appendToRawQueryStringBuilder(StringBuilder sb) {
            sb.append(this.rawKey);
            if (this.rawValue != null) {
                sb.append('=').append(this.rawValue);
            }
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Entry)) {
                return false;
            }
            Entry entry = (Entry) obj;
            return Objects.equals(this.rawKey, entry.rawKey) && Objects.equals(this.rawValue, entry.rawValue);
        }

        public int hashCode() {
            return Objects.hash(this.rawKey, this.rawValue);
        }

        public String toString() {
            StringBuilder sb = new StringBuilder();
            appendToRawQueryStringBuilder(sb);
            return sb.toString();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static String decode(String str) {
        try {
            return URLDecoder.decode(str, UTF_8);
        } catch (UnsupportedEncodingException e) {
            throw new AssertionError("UTF-8 is not supported", e);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static String encode(String str) {
        try {
            return URLEncoder.encode(str, UTF_8);
        } catch (UnsupportedEncodingException e) {
            throw new AssertionError("UTF-8 is not supported", e);
        }
    }
}
