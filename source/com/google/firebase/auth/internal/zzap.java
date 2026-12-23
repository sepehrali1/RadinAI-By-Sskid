package com.google.firebase.auth.internal;

import android.text.TextUtils;
import com.google.android.gms.common.api.Status;
import com.google.firebase.FirebaseError;
import io.ktor.sse.ServerSentEventKt;
import java.util.Arrays;
import java.util.List;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@25.0.0 */
/* JADX INFO: loaded from: classes5.dex */
public final class zzap {
    public static Status zza(String str) {
        String str2;
        if (TextUtils.isEmpty(str)) {
            return new Status(FirebaseError.ERROR_INTERNAL_ERROR);
        }
        String[] strArrSplit = str.split(ServerSentEventKt.COLON, 2);
        strArrSplit[0] = strArrSplit[0].trim();
        if (strArrSplit.length > 1 && (str2 = strArrSplit[1]) != null) {
            strArrSplit[1] = str2.trim();
        }
        List listAsList = Arrays.asList(strArrSplit);
        return listAsList.size() > 1 ? zzb((String) listAsList.get(0), (String) listAsList.get(1)) : zzb((String) listAsList.get(0), null);
    }

    /* JADX WARN: Code duplicated, block: B:142:0x0222  */
    /* JADX WARN: Code duplicated, block: B:154:0x0252  */
    /* JADX WARN: Code duplicated, block: B:166:0x0280  */
    /* JADX WARN: Code duplicated, block: B:190:0x02e0  */
    /* JADX WARN: Code duplicated, block: B:241:0x03a8  */
    /* JADX WARN: Code duplicated, block: B:64:0x00ef  */
    private static Status zzb(String str, String str2) {
        int i;
        switch (str) {
            case "USER_CANCELLED":
                i = 18001;
                break;
            case "INVALID_RECIPIENT_EMAIL":
                i = 17033;
                break;
            case "WEB_CONTEXT_ALREADY_PRESENTED":
                i = 17057;
                break;
            case "INTERNAL_SUCCESS_SIGN_OUT":
                i = 17091;
                break;
            case "INVALID_IDP_RESPONSE":
                i = FirebaseError.ERROR_INVALID_CREDENTIAL;
                break;
            case "DYNAMIC_LINK_NOT_ACTIVATED":
                i = 17068;
                break;
            case "QUOTA_EXCEEDED":
                i = 17052;
                break;
            case "WEB_NETWORK_REQUEST_FAILED":
                i = 17061;
                break;
            case "INVALID_RECAPTCHA_VERSION":
                i = 17206;
                break;
            case "RECAPTCHA_NOT_ENABLED":
                i = 17200;
                break;
            case "EXPIRED_OOB_CODE":
                i = 17029;
                break;
            case "UNAUTHORIZED_DOMAIN":
                i = 17038;
                break;
            case "INVALID_OOB_CODE":
                i = 17030;
                break;
            case "MISSING_EMAIL":
                i = 17034;
                break;
            case "INVALID_CODE":
                i = 17044;
                break;
            case "INVALID_HOSTING_LINK_DOMAIN":
                i = 17214;
                break;
            case "TOKEN_EXPIRED":
                i = FirebaseError.ERROR_USER_TOKEN_EXPIRED;
                break;
            case "INVALID_TENANT_ID":
                i = 17079;
                break;
            case "ALTERNATE_CLIENT_IDENTIFIER_REQUIRED":
                i = 18002;
                break;
            case "INVALID_SESSION_INFO":
                i = 17046;
                break;
            case "SECOND_FACTOR_EXISTS":
                i = 17087;
                break;
            case "INVALID_EMAIL":
                i = FirebaseError.ERROR_INVALID_EMAIL;
                break;
            case "ADMIN_ONLY_OPERATION":
                i = 17085;
                break;
            case "MISSING_OR_INVALID_NONCE":
                i = 17094;
                break;
            case "INVALID_CERT_HASH":
                i = 17064;
                break;
            case "NO_SUCH_PROVIDER":
                i = FirebaseError.ERROR_NO_SUCH_PROVIDER;
                break;
            case "MFA_ENROLLMENT_NOT_FOUND":
                i = 17084;
                break;
            case "MISSING_PASSWORD":
                i = 17035;
                break;
            case "CREDENTIAL_TOO_OLD_LOGIN_AGAIN":
                i = FirebaseError.ERROR_REQUIRES_RECENT_LOGIN;
                break;
            case "TIMEOUT":
                i = FirebaseError.ERROR_NETWORK_REQUEST_FAILED;
                break;
            case "INVALID_REQ_TYPE":
                i = 17207;
                break;
            case "INVALID_LOGIN_CREDENTIALS":
                i = FirebaseError.ERROR_INVALID_CREDENTIAL;
                break;
            case "INVALID_RECAPTCHA_ACTION":
                i = 17203;
                break;
            case "OPERATION_NOT_ALLOWED":
                i = FirebaseError.ERROR_OPERATION_NOT_ALLOWED;
                break;
            case "WEB_INTERNAL_ERROR":
                i = 17062;
                break;
            case "SECOND_FACTOR_LIMIT_EXCEEDED":
                i = 17088;
                break;
            case "MISSING_MFA_ENROLLMENT_ID":
                i = 17082;
                break;
            case "USER_NOT_FOUND":
                i = FirebaseError.ERROR_USER_NOT_FOUND;
                break;
            case "CAPTCHA_CHECK_FAILED":
                i = 17056;
                break;
            case "WEAK_PASSWORD":
                i = FirebaseError.ERROR_WEAK_PASSWORD;
                break;
            case "EMAIL_NOT_FOUND":
                i = FirebaseError.ERROR_USER_NOT_FOUND;
                break;
            case "UNSUPPORTED_FIRST_FACTOR":
                i = 17089;
                break;
            case "INVALID_SENDER":
                i = 17032;
                break;
            case "MISSING_PHONE_NUMBER":
                i = 17041;
                break;
            case "INVALID_DYNAMIC_LINK_DOMAIN":
                i = 17074;
                break;
            case "MISSING_MFA_PENDING_CREDENTIAL":
                i = 17081;
                break;
            case "UNSUPPORTED_PASSTHROUGH_OPERATION":
                i = 17095;
                break;
            case "EMAIL_EXISTS":
                i = FirebaseError.ERROR_EMAIL_ALREADY_IN_USE;
                break;
            case "INVALID_ID_TOKEN":
                i = FirebaseError.ERROR_INVALID_USER_TOKEN;
                break;
            case "WEB_STORAGE_UNSUPPORTED":
                i = 17065;
                break;
            case "MISSING_CLIENT_TYPE":
                i = 17204;
                break;
            case "MISSING_RECAPTCHA_VERSION":
                i = 17205;
                break;
            case "PASSWORD_LOGIN_DISABLED":
                i = FirebaseError.ERROR_OPERATION_NOT_ALLOWED;
                break;
            case "UNVERIFIED_EMAIL":
                i = 17086;
                break;
            case "REJECTED_CREDENTIAL":
                i = 17075;
                break;
            case "INVALID_MFA_PENDING_CREDENTIAL":
                i = 17083;
                break;
            case "INVALID_VERIFICATION_PROOF":
                i = 17049;
                break;
            case "INVALID_PROVIDER_ID":
                i = 17071;
                break;
            case "CREDENTIAL_MISMATCH":
                i = FirebaseError.ERROR_CUSTOM_TOKEN_MISMATCH;
                break;
            case "WEB_CONTEXT_CANCELED":
                i = 17058;
                break;
            case "REQUIRES_SECOND_FACTOR_AUTH":
                i = 17078;
                break;
            case "MISSING_CLIENT_IDENTIFIER":
                i = 17093;
                break;
            case "INVALID_MESSAGE_PAYLOAD":
                i = 17031;
                break;
            case "RESET_PASSWORD_EXCEED_LIMIT":
                i = FirebaseError.ERROR_TOO_MANY_REQUESTS;
                break;
            case "INVALID_PENDING_TOKEN":
                i = FirebaseError.ERROR_INVALID_CREDENTIAL;
                break;
            case "INVALID_CUSTOM_TOKEN":
                i = FirebaseError.ERROR_INVALID_CUSTOM_TOKEN;
                break;
            case "INVALID_PASSWORD":
                i = FirebaseError.ERROR_WRONG_PASSWORD;
                break;
            case "<<Network Error>>":
                i = FirebaseError.ERROR_NETWORK_REQUEST_FAILED;
                break;
            case "INVALID_RECAPTCHA_TOKEN":
                i = 17202;
                break;
            case "SESSION_EXPIRED":
                i = 17051;
                break;
            case "MISSING_CODE":
                i = 17043;
                break;
            case "FEDERATED_USER_ID_ALREADY_LINKED":
                i = FirebaseError.ERROR_CREDENTIAL_ALREADY_IN_USE;
                break;
            case "MISSING_RECAPTCHA_TOKEN":
                i = 17201;
                break;
            case "INVALID_IDENTIFIER":
                i = FirebaseError.ERROR_INVALID_EMAIL;
                break;
            case "USER_DISABLED":
                i = FirebaseError.ERROR_USER_DISABLED;
                break;
            case "INVALID_PHONE_NUMBER":
                i = 17042;
                break;
            case "INVALID_APP_CREDENTIAL":
                i = FirebaseError.ERROR_APP_NOT_AUTHORIZED;
                break;
            case "TOO_MANY_ATTEMPTS_TRY_LATER":
                i = FirebaseError.ERROR_TOO_MANY_REQUESTS;
                break;
            case "PASSWORD_DOES_NOT_MEET_REQUIREMENTS":
                i = 17211;
                break;
            case "MISSING_CONTINUE_URI":
                i = 17040;
                break;
            case "MISSING_SESSION_INFO":
                i = 17045;
                break;
            case "EMAIL_CHANGE_NEEDS_VERIFICATION":
                i = 17090;
                break;
            case "UNSUPPORTED_TENANT_OPERATION":
                i = 17073;
                break;
            default:
                i = 17499;
                break;
        }
        if (i != 17499) {
            return new Status(i, str2);
        }
        if (str2 == null) {
            return new Status(FirebaseError.ERROR_INTERNAL_ERROR, str);
        }
        return new Status(FirebaseError.ERROR_INTERNAL_ERROR, str + AbstractJsonLexerKt.COLON + str2);
    }
}
