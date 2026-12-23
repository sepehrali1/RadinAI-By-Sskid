package com.google.shopping.type;

import com.google.protobuf.AbstractMessageLite;
import com.google.protobuf.ByteString;
import com.google.protobuf.CodedInputStream;
import com.google.protobuf.ExtensionRegistryLite;
import com.google.protobuf.GeneratedMessageLite;
import com.google.protobuf.Internal;
import com.google.protobuf.InvalidProtocolBufferException;
import com.google.protobuf.Parser;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

/* JADX INFO: loaded from: classes6.dex */
public final class CustomAttribute extends GeneratedMessageLite<CustomAttribute, Builder> implements CustomAttributeOrBuilder {
    private static final CustomAttribute DEFAULT_INSTANCE;
    public static final int GROUP_VALUES_FIELD_NUMBER = 3;
    public static final int NAME_FIELD_NUMBER = 1;
    private static volatile Parser<CustomAttribute> PARSER = null;
    public static final int VALUE_FIELD_NUMBER = 2;
    private int bitField0_;
    private String name_ = "";
    private String value_ = "";
    private Internal.ProtobufList<CustomAttribute> groupValues_ = emptyProtobufList();

    private CustomAttribute() {
    }

    @Override // com.google.shopping.type.CustomAttributeOrBuilder
    public boolean hasName() {
        return (this.bitField0_ & 1) != 0;
    }

    @Override // com.google.shopping.type.CustomAttributeOrBuilder
    public String getName() {
        return this.name_;
    }

    @Override // com.google.shopping.type.CustomAttributeOrBuilder
    public ByteString getNameBytes() {
        return ByteString.copyFromUtf8(this.name_);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setName(String str) {
        Objects.requireNonNull(str);
        this.bitField0_ |= 1;
        this.name_ = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearName() {
        this.bitField0_ &= -2;
        this.name_ = getDefaultInstance().getName();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setNameBytes(ByteString byteString) {
        checkByteStringIsUtf8(byteString);
        this.name_ = byteString.toStringUtf8();
        this.bitField0_ |= 1;
    }

    @Override // com.google.shopping.type.CustomAttributeOrBuilder
    public boolean hasValue() {
        return (this.bitField0_ & 2) != 0;
    }

    @Override // com.google.shopping.type.CustomAttributeOrBuilder
    public String getValue() {
        return this.value_;
    }

    @Override // com.google.shopping.type.CustomAttributeOrBuilder
    public ByteString getValueBytes() {
        return ByteString.copyFromUtf8(this.value_);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setValue(String str) {
        Objects.requireNonNull(str);
        this.bitField0_ |= 2;
        this.value_ = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearValue() {
        this.bitField0_ &= -3;
        this.value_ = getDefaultInstance().getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setValueBytes(ByteString byteString) {
        checkByteStringIsUtf8(byteString);
        this.value_ = byteString.toStringUtf8();
        this.bitField0_ |= 2;
    }

    @Override // com.google.shopping.type.CustomAttributeOrBuilder
    public List<CustomAttribute> getGroupValuesList() {
        return this.groupValues_;
    }

    public List<? extends CustomAttributeOrBuilder> getGroupValuesOrBuilderList() {
        return this.groupValues_;
    }

    @Override // com.google.shopping.type.CustomAttributeOrBuilder
    public int getGroupValuesCount() {
        return this.groupValues_.size();
    }

    @Override // com.google.shopping.type.CustomAttributeOrBuilder
    public CustomAttribute getGroupValues(int i) {
        return this.groupValues_.get(i);
    }

    public CustomAttributeOrBuilder getGroupValuesOrBuilder(int i) {
        return this.groupValues_.get(i);
    }

    private void ensureGroupValuesIsMutable() {
        Internal.ProtobufList<CustomAttribute> protobufList = this.groupValues_;
        if (protobufList.isModifiable()) {
            return;
        }
        this.groupValues_ = GeneratedMessageLite.mutableCopy(protobufList);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setGroupValues(int i, CustomAttribute customAttribute) {
        Objects.requireNonNull(customAttribute);
        ensureGroupValuesIsMutable();
        this.groupValues_.set(i, customAttribute);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addGroupValues(CustomAttribute customAttribute) {
        Objects.requireNonNull(customAttribute);
        ensureGroupValuesIsMutable();
        this.groupValues_.add(customAttribute);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addGroupValues(int i, CustomAttribute customAttribute) {
        Objects.requireNonNull(customAttribute);
        ensureGroupValuesIsMutable();
        this.groupValues_.add(i, customAttribute);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addAllGroupValues(Iterable<? extends CustomAttribute> iterable) {
        ensureGroupValuesIsMutable();
        AbstractMessageLite.addAll(iterable, this.groupValues_);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearGroupValues() {
        this.groupValues_ = emptyProtobufList();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void removeGroupValues(int i) {
        ensureGroupValuesIsMutable();
        this.groupValues_.remove(i);
    }

    public static CustomAttribute parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
        return (CustomAttribute) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
    }

    public static CustomAttribute parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (CustomAttribute) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
    }

    public static CustomAttribute parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
        return (CustomAttribute) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
    }

    public static CustomAttribute parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (CustomAttribute) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
    }

    public static CustomAttribute parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
        return (CustomAttribute) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
    }

    public static CustomAttribute parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (CustomAttribute) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
    }

    public static CustomAttribute parseFrom(InputStream inputStream) throws IOException {
        return (CustomAttribute) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static CustomAttribute parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (CustomAttribute) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static CustomAttribute parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (CustomAttribute) parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static CustomAttribute parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (CustomAttribute) parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static CustomAttribute parseFrom(CodedInputStream codedInputStream) throws IOException {
        return (CustomAttribute) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
    }

    public static CustomAttribute parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (CustomAttribute) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
    }

    public static Builder newBuilder() {
        return (Builder) DEFAULT_INSTANCE.createBuilder();
    }

    public static Builder newBuilder(CustomAttribute customAttribute) {
        return (Builder) DEFAULT_INSTANCE.createBuilder(customAttribute);
    }

    public static final class Builder extends GeneratedMessageLite.Builder<CustomAttribute, Builder> implements CustomAttributeOrBuilder {
        /* synthetic */ Builder(AnonymousClass1 anonymousClass1) {
            this();
        }

        private Builder() {
            super(CustomAttribute.DEFAULT_INSTANCE);
        }

        @Override // com.google.shopping.type.CustomAttributeOrBuilder
        public boolean hasName() {
            return ((CustomAttribute) this.instance).hasName();
        }

        @Override // com.google.shopping.type.CustomAttributeOrBuilder
        public String getName() {
            return ((CustomAttribute) this.instance).getName();
        }

        @Override // com.google.shopping.type.CustomAttributeOrBuilder
        public ByteString getNameBytes() {
            return ((CustomAttribute) this.instance).getNameBytes();
        }

        public Builder setName(String str) {
            copyOnWrite();
            ((CustomAttribute) this.instance).setName(str);
            return this;
        }

        public Builder clearName() {
            copyOnWrite();
            ((CustomAttribute) this.instance).clearName();
            return this;
        }

        public Builder setNameBytes(ByteString byteString) {
            copyOnWrite();
            ((CustomAttribute) this.instance).setNameBytes(byteString);
            return this;
        }

        @Override // com.google.shopping.type.CustomAttributeOrBuilder
        public boolean hasValue() {
            return ((CustomAttribute) this.instance).hasValue();
        }

        @Override // com.google.shopping.type.CustomAttributeOrBuilder
        public String getValue() {
            return ((CustomAttribute) this.instance).getValue();
        }

        @Override // com.google.shopping.type.CustomAttributeOrBuilder
        public ByteString getValueBytes() {
            return ((CustomAttribute) this.instance).getValueBytes();
        }

        public Builder setValue(String str) {
            copyOnWrite();
            ((CustomAttribute) this.instance).setValue(str);
            return this;
        }

        public Builder clearValue() {
            copyOnWrite();
            ((CustomAttribute) this.instance).clearValue();
            return this;
        }

        public Builder setValueBytes(ByteString byteString) {
            copyOnWrite();
            ((CustomAttribute) this.instance).setValueBytes(byteString);
            return this;
        }

        @Override // com.google.shopping.type.CustomAttributeOrBuilder
        public List<CustomAttribute> getGroupValuesList() {
            return Collections.unmodifiableList(((CustomAttribute) this.instance).getGroupValuesList());
        }

        @Override // com.google.shopping.type.CustomAttributeOrBuilder
        public int getGroupValuesCount() {
            return ((CustomAttribute) this.instance).getGroupValuesCount();
        }

        @Override // com.google.shopping.type.CustomAttributeOrBuilder
        public CustomAttribute getGroupValues(int i) {
            return ((CustomAttribute) this.instance).getGroupValues(i);
        }

        public Builder setGroupValues(int i, CustomAttribute customAttribute) {
            copyOnWrite();
            ((CustomAttribute) this.instance).setGroupValues(i, customAttribute);
            return this;
        }

        public Builder setGroupValues(int i, Builder builder) {
            copyOnWrite();
            ((CustomAttribute) this.instance).setGroupValues(i, builder.build());
            return this;
        }

        public Builder addGroupValues(CustomAttribute customAttribute) {
            copyOnWrite();
            ((CustomAttribute) this.instance).addGroupValues(customAttribute);
            return this;
        }

        public Builder addGroupValues(int i, CustomAttribute customAttribute) {
            copyOnWrite();
            ((CustomAttribute) this.instance).addGroupValues(i, customAttribute);
            return this;
        }

        public Builder addGroupValues(Builder builder) {
            copyOnWrite();
            ((CustomAttribute) this.instance).addGroupValues(builder.build());
            return this;
        }

        public Builder addGroupValues(int i, Builder builder) {
            copyOnWrite();
            ((CustomAttribute) this.instance).addGroupValues(i, builder.build());
            return this;
        }

        public Builder addAllGroupValues(Iterable<? extends CustomAttribute> iterable) {
            copyOnWrite();
            ((CustomAttribute) this.instance).addAllGroupValues(iterable);
            return this;
        }

        public Builder clearGroupValues() {
            copyOnWrite();
            ((CustomAttribute) this.instance).clearGroupValues();
            return this;
        }

        public Builder removeGroupValues(int i) {
            copyOnWrite();
            ((CustomAttribute) this.instance).removeGroupValues(i);
            return this;
        }
    }

    /* JADX INFO: renamed from: com.google.shopping.type.CustomAttribute$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke;

        static {
            int[] iArr = new int[GeneratedMessageLite.MethodToInvoke.values().length];
            $SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke = iArr;
            try {
                iArr[GeneratedMessageLite.MethodToInvoke.NEW_MUTABLE_INSTANCE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[GeneratedMessageLite.MethodToInvoke.NEW_BUILDER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[GeneratedMessageLite.MethodToInvoke.BUILD_MESSAGE_INFO.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[GeneratedMessageLite.MethodToInvoke.GET_DEFAULT_INSTANCE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                $SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[GeneratedMessageLite.MethodToInvoke.GET_PARSER.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                $SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[GeneratedMessageLite.MethodToInvoke.GET_MEMOIZED_IS_INITIALIZED.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                $SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[GeneratedMessageLite.MethodToInvoke.SET_MEMOIZED_IS_INITIALIZED.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
        }
    }

    @Override // com.google.protobuf.GeneratedMessageLite
    protected final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
        Parser defaultInstanceBasedParser;
        int i = AnonymousClass1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[methodToInvoke.ordinal()];
        AnonymousClass1 anonymousClass1 = null;
        switch (i) {
            case 1:
                return new CustomAttribute();
            case 2:
                return new Builder(anonymousClass1);
            case 3:
                return newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0001\u0000\u0001ለ\u0000\u0002ለ\u0001\u0003\u001b", new Object[]{"bitField0_", "name_", "value_", "groupValues_", CustomAttribute.class});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                Parser<CustomAttribute> parser = PARSER;
                if (parser != null) {
                    return parser;
                }
                synchronized (CustomAttribute.class) {
                    defaultInstanceBasedParser = PARSER;
                    if (defaultInstanceBasedParser == null) {
                        defaultInstanceBasedParser = new GeneratedMessageLite.DefaultInstanceBasedParser(DEFAULT_INSTANCE);
                        PARSER = defaultInstanceBasedParser;
                    }
                    break;
                }
                return defaultInstanceBasedParser;
            case 6:
                return (byte) 1;
            default:
                throw null;
        }
    }

    static {
        CustomAttribute customAttribute = new CustomAttribute();
        DEFAULT_INSTANCE = customAttribute;
        GeneratedMessageLite.registerDefaultInstance(CustomAttribute.class, customAttribute);
    }

    public static CustomAttribute getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static Parser<CustomAttribute> parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }
}
