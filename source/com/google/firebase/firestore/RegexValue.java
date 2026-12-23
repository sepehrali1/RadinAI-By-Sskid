package com.google.firebase.firestore;

import java.util.Objects;

/* JADX INFO: loaded from: classes5.dex */
public final class RegexValue {
    public final String options;
    public final String pattern;

    public RegexValue(String str, String str2) {
        Objects.requireNonNull(str, "Provided pattern must not be null.");
        Objects.requireNonNull(str2, "Provided options must not be null.");
        this.pattern = str;
        this.options = str2;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof RegexValue)) {
            return false;
        }
        RegexValue regexValue = (RegexValue) obj;
        return this.pattern.equals(regexValue.pattern) && this.options.equals(regexValue.options);
    }

    public int hashCode() {
        return (this.pattern.hashCode() * 31) + this.options.hashCode();
    }

    public String toString() {
        return "RegexValue{pattern='" + this.pattern + "', options='" + this.options + "'}";
    }
}
