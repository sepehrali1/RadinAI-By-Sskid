package io.grpc.internal;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.security.GeneralSecurityException;
import java.security.KeyStore;
import java.security.cert.CertificateException;
import java.security.cert.CertificateFactory;
import java.security.cert.X509Certificate;
import java.util.List;
import javax.net.ssl.TrustManager;
import javax.net.ssl.TrustManagerFactory;
import javax.net.ssl.X509TrustManager;

/* JADX INFO: loaded from: classes6.dex */
public final class CertificateUtils {
    private static final Class<?> x509ExtendedTrustManagerClass;

    static {
        Class<?> cls;
        try {
            cls = Class.forName("javax.net.ssl.X509ExtendedTrustManager");
        } catch (ClassNotFoundException unused) {
            cls = null;
        }
        x509ExtendedTrustManagerClass = cls;
    }

    public static TrustManager[] createTrustManager(byte[] bArr) throws GeneralSecurityException {
        ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bArr);
        try {
            return createTrustManager(byteArrayInputStream);
        } finally {
            GrpcUtil.closeQuietly(byteArrayInputStream);
        }
    }

    public static TrustManager[] createTrustManager(InputStream inputStream) throws GeneralSecurityException {
        KeyStore keyStore = KeyStore.getInstance(KeyStore.getDefaultType());
        try {
            keyStore.load(null, null);
            for (X509Certificate x509Certificate : getX509Certificates(inputStream)) {
                keyStore.setCertificateEntry(x509Certificate.getSubjectX500Principal().getName("RFC2253"), x509Certificate);
            }
            TrustManagerFactory trustManagerFactory = TrustManagerFactory.getInstance(TrustManagerFactory.getDefaultAlgorithm());
            trustManagerFactory.init(keyStore);
            return trustManagerFactory.getTrustManagers();
        } catch (IOException e) {
            throw new GeneralSecurityException(e);
        }
    }

    public static X509TrustManager getX509ExtendedTrustManager(List<TrustManager> list) {
        if (x509ExtendedTrustManagerClass == null) {
            return null;
        }
        for (TrustManager trustManager : list) {
            if (x509ExtendedTrustManagerClass.isInstance(trustManager)) {
                return (X509TrustManager) trustManager;
            }
        }
        return null;
    }

    private static X509Certificate[] getX509Certificates(InputStream inputStream) throws CertificateException {
        return (X509Certificate[]) CertificateFactory.getInstance("X.509").generateCertificates(inputStream).toArray(new X509Certificate[0]);
    }
}
