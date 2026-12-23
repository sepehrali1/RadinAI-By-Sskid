package com.google.api;

import com.google.protobuf.Internal;

/* JADX INFO: loaded from: classes4.dex */
public enum ErrorReason implements Internal.EnumLite {
    ERROR_REASON_UNSPECIFIED(0),
    SERVICE_DISABLED(1),
    BILLING_DISABLED(2),
    API_KEY_INVALID(3),
    API_KEY_SERVICE_BLOCKED(4),
    API_KEY_HTTP_REFERRER_BLOCKED(7),
    API_KEY_IP_ADDRESS_BLOCKED(8),
    API_KEY_ANDROID_APP_BLOCKED(9),
    API_KEY_IOS_APP_BLOCKED(13),
    RATE_LIMIT_EXCEEDED(5),
    RESOURCE_QUOTA_EXCEEDED(6),
    LOCATION_TAX_POLICY_VIOLATED(10),
    USER_PROJECT_DENIED(11),
    CONSUMER_SUSPENDED(12),
    CONSUMER_INVALID(14),
    SECURITY_POLICY_VIOLATED(15),
    ACCESS_TOKEN_EXPIRED(16),
    ACCESS_TOKEN_SCOPE_INSUFFICIENT(17),
    ACCOUNT_STATE_INVALID(18),
    ACCESS_TOKEN_TYPE_UNSUPPORTED(19),
    CREDENTIALS_MISSING(20),
    RESOURCE_PROJECT_INVALID(21),
    SESSION_COOKIE_INVALID(23),
    USER_BLOCKED_BY_ADMIN(24),
    RESOURCE_USAGE_RESTRICTION_VIOLATED(25),
    SYSTEM_PARAMETER_UNSUPPORTED(26),
    ORG_RESTRICTION_VIOLATION(27),
    ORG_RESTRICTION_HEADER_INVALID(28),
    SERVICE_NOT_VISIBLE(29),
    GCP_SUSPENDED(30),
    LOCATION_POLICY_VIOLATED(31),
    MISSING_ORIGIN(33),
    OVERLOADED_CREDENTIALS(34),
    LOCATION_ORG_POLICY_VIOLATED(35),
    TLS_ORG_POLICY_VIOLATED(36),
    EMULATOR_QUOTA_EXCEEDED(38),
    CREDENTIAL_ANDROID_APP_INVALID(39),
    IAM_PERMISSION_DENIED(41),
    JWT_TOKEN_INVALID(42),
    CREDENTIAL_TYPE_UNSUPPORTED(43),
    ACCOUNT_TYPE_UNSUPPORTED(44),
    ENDPOINT_USAGE_RESTRICTION_VIOLATED(45),
    TLS_CIPHER_RESTRICTION_VIOLATED(46),
    MCP_SERVER_DISABLED(47),
    UNRECOGNIZED(-1);

    public static final int ACCESS_TOKEN_EXPIRED_VALUE = 16;
    public static final int ACCESS_TOKEN_SCOPE_INSUFFICIENT_VALUE = 17;
    public static final int ACCESS_TOKEN_TYPE_UNSUPPORTED_VALUE = 19;
    public static final int ACCOUNT_STATE_INVALID_VALUE = 18;
    public static final int ACCOUNT_TYPE_UNSUPPORTED_VALUE = 44;
    public static final int API_KEY_ANDROID_APP_BLOCKED_VALUE = 9;
    public static final int API_KEY_HTTP_REFERRER_BLOCKED_VALUE = 7;
    public static final int API_KEY_INVALID_VALUE = 3;
    public static final int API_KEY_IOS_APP_BLOCKED_VALUE = 13;
    public static final int API_KEY_IP_ADDRESS_BLOCKED_VALUE = 8;
    public static final int API_KEY_SERVICE_BLOCKED_VALUE = 4;
    public static final int BILLING_DISABLED_VALUE = 2;
    public static final int CONSUMER_INVALID_VALUE = 14;
    public static final int CONSUMER_SUSPENDED_VALUE = 12;
    public static final int CREDENTIALS_MISSING_VALUE = 20;
    public static final int CREDENTIAL_ANDROID_APP_INVALID_VALUE = 39;
    public static final int CREDENTIAL_TYPE_UNSUPPORTED_VALUE = 43;
    public static final int EMULATOR_QUOTA_EXCEEDED_VALUE = 38;
    public static final int ENDPOINT_USAGE_RESTRICTION_VIOLATED_VALUE = 45;
    public static final int ERROR_REASON_UNSPECIFIED_VALUE = 0;
    public static final int GCP_SUSPENDED_VALUE = 30;
    public static final int IAM_PERMISSION_DENIED_VALUE = 41;
    public static final int JWT_TOKEN_INVALID_VALUE = 42;
    public static final int LOCATION_ORG_POLICY_VIOLATED_VALUE = 35;
    public static final int LOCATION_POLICY_VIOLATED_VALUE = 31;
    public static final int LOCATION_TAX_POLICY_VIOLATED_VALUE = 10;
    public static final int MCP_SERVER_DISABLED_VALUE = 47;
    public static final int MISSING_ORIGIN_VALUE = 33;
    public static final int ORG_RESTRICTION_HEADER_INVALID_VALUE = 28;
    public static final int ORG_RESTRICTION_VIOLATION_VALUE = 27;
    public static final int OVERLOADED_CREDENTIALS_VALUE = 34;
    public static final int RATE_LIMIT_EXCEEDED_VALUE = 5;
    public static final int RESOURCE_PROJECT_INVALID_VALUE = 21;
    public static final int RESOURCE_QUOTA_EXCEEDED_VALUE = 6;
    public static final int RESOURCE_USAGE_RESTRICTION_VIOLATED_VALUE = 25;
    public static final int SECURITY_POLICY_VIOLATED_VALUE = 15;
    public static final int SERVICE_DISABLED_VALUE = 1;
    public static final int SERVICE_NOT_VISIBLE_VALUE = 29;
    public static final int SESSION_COOKIE_INVALID_VALUE = 23;
    public static final int SYSTEM_PARAMETER_UNSUPPORTED_VALUE = 26;
    public static final int TLS_CIPHER_RESTRICTION_VIOLATED_VALUE = 46;
    public static final int TLS_ORG_POLICY_VIOLATED_VALUE = 36;
    public static final int USER_BLOCKED_BY_ADMIN_VALUE = 24;
    public static final int USER_PROJECT_DENIED_VALUE = 11;
    private static final Internal.EnumLiteMap<ErrorReason> internalValueMap = new Internal.EnumLiteMap<ErrorReason>() { // from class: com.google.api.ErrorReason.1
        @Override // com.google.protobuf.Internal.EnumLiteMap
        public ErrorReason findValueByNumber(int i) {
            return ErrorReason.forNumber(i);
        }
    };
    private final int value;

    @Override // com.google.protobuf.Internal.EnumLite
    public final int getNumber() {
        if (this == UNRECOGNIZED) {
            return Internal.throwCannotGetNumberOfUnrecognized();
        }
        return this.value;
    }

    @Deprecated
    public static ErrorReason valueOf(int i) {
        return forNumber(i);
    }

    public static ErrorReason forNumber(int i) {
        switch (i) {
            case 0:
                return ERROR_REASON_UNSPECIFIED;
            case 1:
                return SERVICE_DISABLED;
            case 2:
                return BILLING_DISABLED;
            case 3:
                return API_KEY_INVALID;
            case 4:
                return API_KEY_SERVICE_BLOCKED;
            case 5:
                return RATE_LIMIT_EXCEEDED;
            case 6:
                return RESOURCE_QUOTA_EXCEEDED;
            case 7:
                return API_KEY_HTTP_REFERRER_BLOCKED;
            case 8:
                return API_KEY_IP_ADDRESS_BLOCKED;
            case 9:
                return API_KEY_ANDROID_APP_BLOCKED;
            case 10:
                return LOCATION_TAX_POLICY_VIOLATED;
            case 11:
                return USER_PROJECT_DENIED;
            case 12:
                return CONSUMER_SUSPENDED;
            case 13:
                return API_KEY_IOS_APP_BLOCKED;
            case 14:
                return CONSUMER_INVALID;
            case 15:
                return SECURITY_POLICY_VIOLATED;
            case 16:
                return ACCESS_TOKEN_EXPIRED;
            case 17:
                return ACCESS_TOKEN_SCOPE_INSUFFICIENT;
            case 18:
                return ACCOUNT_STATE_INVALID;
            case 19:
                return ACCESS_TOKEN_TYPE_UNSUPPORTED;
            case 20:
                return CREDENTIALS_MISSING;
            case 21:
                return RESOURCE_PROJECT_INVALID;
            case 22:
            case 32:
            case 37:
            case 40:
            default:
                return null;
            case 23:
                return SESSION_COOKIE_INVALID;
            case 24:
                return USER_BLOCKED_BY_ADMIN;
            case 25:
                return RESOURCE_USAGE_RESTRICTION_VIOLATED;
            case 26:
                return SYSTEM_PARAMETER_UNSUPPORTED;
            case 27:
                return ORG_RESTRICTION_VIOLATION;
            case 28:
                return ORG_RESTRICTION_HEADER_INVALID;
            case 29:
                return SERVICE_NOT_VISIBLE;
            case 30:
                return GCP_SUSPENDED;
            case 31:
                return LOCATION_POLICY_VIOLATED;
            case 33:
                return MISSING_ORIGIN;
            case 34:
                return OVERLOADED_CREDENTIALS;
            case 35:
                return LOCATION_ORG_POLICY_VIOLATED;
            case 36:
                return TLS_ORG_POLICY_VIOLATED;
            case 38:
                return EMULATOR_QUOTA_EXCEEDED;
            case 39:
                return CREDENTIAL_ANDROID_APP_INVALID;
            case 41:
                return IAM_PERMISSION_DENIED;
            case 42:
                return JWT_TOKEN_INVALID;
            case 43:
                return CREDENTIAL_TYPE_UNSUPPORTED;
            case 44:
                return ACCOUNT_TYPE_UNSUPPORTED;
            case 45:
                return ENDPOINT_USAGE_RESTRICTION_VIOLATED;
            case 46:
                return TLS_CIPHER_RESTRICTION_VIOLATED;
            case 47:
                return MCP_SERVER_DISABLED;
        }
    }

    public static Internal.EnumLiteMap<ErrorReason> internalGetValueMap() {
        return internalValueMap;
    }

    public static Internal.EnumVerifier internalGetVerifier() {
        return ErrorReasonVerifier.INSTANCE;
    }

    private static final class ErrorReasonVerifier implements Internal.EnumVerifier {
        static final Internal.EnumVerifier INSTANCE = new ErrorReasonVerifier();

        private ErrorReasonVerifier() {
        }

        @Override // com.google.protobuf.Internal.EnumVerifier
        public boolean isInRange(int i) {
            return ErrorReason.forNumber(i) != null;
        }
    }

    ErrorReason(int i) {
        this.value = i;
    }
}
