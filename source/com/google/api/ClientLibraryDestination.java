package com.google.api;

import com.google.protobuf.Internal;

/* JADX INFO: loaded from: classes4.dex */
public enum ClientLibraryDestination implements Internal.EnumLite {
    CLIENT_LIBRARY_DESTINATION_UNSPECIFIED(0),
    GITHUB(10),
    PACKAGE_MANAGER(20),
    UNRECOGNIZED(-1);

    public static final int CLIENT_LIBRARY_DESTINATION_UNSPECIFIED_VALUE = 0;
    public static final int GITHUB_VALUE = 10;
    public static final int PACKAGE_MANAGER_VALUE = 20;
    private static final Internal.EnumLiteMap<ClientLibraryDestination> internalValueMap = new Internal.EnumLiteMap<ClientLibraryDestination>() { // from class: com.google.api.ClientLibraryDestination.1
        @Override // com.google.protobuf.Internal.EnumLiteMap
        public ClientLibraryDestination findValueByNumber(int i) {
            return ClientLibraryDestination.forNumber(i);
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
    public static ClientLibraryDestination valueOf(int i) {
        return forNumber(i);
    }

    public static ClientLibraryDestination forNumber(int i) {
        if (i == 0) {
            return CLIENT_LIBRARY_DESTINATION_UNSPECIFIED;
        }
        if (i == 10) {
            return GITHUB;
        }
        if (i != 20) {
            return null;
        }
        return PACKAGE_MANAGER;
    }

    public static Internal.EnumLiteMap<ClientLibraryDestination> internalGetValueMap() {
        return internalValueMap;
    }

    public static Internal.EnumVerifier internalGetVerifier() {
        return ClientLibraryDestinationVerifier.INSTANCE;
    }

    private static final class ClientLibraryDestinationVerifier implements Internal.EnumVerifier {
        static final Internal.EnumVerifier INSTANCE = new ClientLibraryDestinationVerifier();

        private ClientLibraryDestinationVerifier() {
        }

        @Override // com.google.protobuf.Internal.EnumVerifier
        public boolean isInRange(int i) {
            return ClientLibraryDestination.forNumber(i) != null;
        }
    }

    ClientLibraryDestination(int i) {
        this.value = i;
    }
}
