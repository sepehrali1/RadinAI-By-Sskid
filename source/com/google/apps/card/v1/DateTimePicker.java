package com.google.apps.card.v1;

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
import java.util.Objects;

/* JADX INFO: loaded from: classes5.dex */
public final class DateTimePicker extends GeneratedMessageLite<DateTimePicker, Builder> implements DateTimePickerOrBuilder {
    private static final DateTimePicker DEFAULT_INSTANCE;
    public static final int LABEL_FIELD_NUMBER = 2;
    public static final int NAME_FIELD_NUMBER = 1;
    public static final int ON_CHANGE_ACTION_FIELD_NUMBER = 6;
    private static volatile Parser<DateTimePicker> PARSER = null;
    public static final int TIMEZONE_OFFSET_DATE_FIELD_NUMBER = 5;
    public static final int TYPE_FIELD_NUMBER = 3;
    public static final int VALUE_MS_EPOCH_FIELD_NUMBER = 4;
    private int bitField0_;
    private Action onChangeAction_;
    private int timezoneOffsetDate_;
    private int type_;
    private long valueMsEpoch_;
    private String name_ = "";
    private String label_ = "";

    private DateTimePicker() {
    }

    public enum DateTimePickerType implements Internal.EnumLite {
        DATE_AND_TIME(0),
        DATE_ONLY(1),
        TIME_ONLY(2),
        UNRECOGNIZED(-1);

        public static final int DATE_AND_TIME_VALUE = 0;
        public static final int DATE_ONLY_VALUE = 1;
        public static final int TIME_ONLY_VALUE = 2;
        private static final Internal.EnumLiteMap<DateTimePickerType> internalValueMap = new Internal.EnumLiteMap<DateTimePickerType>() { // from class: com.google.apps.card.v1.DateTimePicker.DateTimePickerType.1
            @Override // com.google.protobuf.Internal.EnumLiteMap
            public DateTimePickerType findValueByNumber(int i) {
                return DateTimePickerType.forNumber(i);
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
        public static DateTimePickerType valueOf(int i) {
            return forNumber(i);
        }

        public static DateTimePickerType forNumber(int i) {
            if (i == 0) {
                return DATE_AND_TIME;
            }
            if (i == 1) {
                return DATE_ONLY;
            }
            if (i != 2) {
                return null;
            }
            return TIME_ONLY;
        }

        public static Internal.EnumLiteMap<DateTimePickerType> internalGetValueMap() {
            return internalValueMap;
        }

        public static Internal.EnumVerifier internalGetVerifier() {
            return DateTimePickerTypeVerifier.INSTANCE;
        }

        private static final class DateTimePickerTypeVerifier implements Internal.EnumVerifier {
            static final Internal.EnumVerifier INSTANCE = new DateTimePickerTypeVerifier();

            private DateTimePickerTypeVerifier() {
            }

            @Override // com.google.protobuf.Internal.EnumVerifier
            public boolean isInRange(int i) {
                return DateTimePickerType.forNumber(i) != null;
            }
        }

        DateTimePickerType(int i) {
            this.value = i;
        }
    }

    @Override // com.google.apps.card.v1.DateTimePickerOrBuilder
    public String getName() {
        return this.name_;
    }

    @Override // com.google.apps.card.v1.DateTimePickerOrBuilder
    public ByteString getNameBytes() {
        return ByteString.copyFromUtf8(this.name_);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setName(String str) {
        Objects.requireNonNull(str);
        this.name_ = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearName() {
        this.name_ = getDefaultInstance().getName();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setNameBytes(ByteString byteString) {
        checkByteStringIsUtf8(byteString);
        this.name_ = byteString.toStringUtf8();
    }

    @Override // com.google.apps.card.v1.DateTimePickerOrBuilder
    public String getLabel() {
        return this.label_;
    }

    @Override // com.google.apps.card.v1.DateTimePickerOrBuilder
    public ByteString getLabelBytes() {
        return ByteString.copyFromUtf8(this.label_);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setLabel(String str) {
        Objects.requireNonNull(str);
        this.label_ = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearLabel() {
        this.label_ = getDefaultInstance().getLabel();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setLabelBytes(ByteString byteString) {
        checkByteStringIsUtf8(byteString);
        this.label_ = byteString.toStringUtf8();
    }

    @Override // com.google.apps.card.v1.DateTimePickerOrBuilder
    public int getTypeValue() {
        return this.type_;
    }

    @Override // com.google.apps.card.v1.DateTimePickerOrBuilder
    public DateTimePickerType getType() {
        DateTimePickerType dateTimePickerTypeForNumber = DateTimePickerType.forNumber(this.type_);
        return dateTimePickerTypeForNumber == null ? DateTimePickerType.UNRECOGNIZED : dateTimePickerTypeForNumber;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setTypeValue(int i) {
        this.type_ = i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setType(DateTimePickerType dateTimePickerType) {
        this.type_ = dateTimePickerType.getNumber();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearType() {
        this.type_ = 0;
    }

    @Override // com.google.apps.card.v1.DateTimePickerOrBuilder
    public boolean hasValueMsEpoch() {
        return (this.bitField0_ & 1) != 0;
    }

    @Override // com.google.apps.card.v1.DateTimePickerOrBuilder
    public long getValueMsEpoch() {
        return this.valueMsEpoch_;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setValueMsEpoch(long j) {
        this.bitField0_ |= 1;
        this.valueMsEpoch_ = j;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearValueMsEpoch() {
        this.bitField0_ &= -2;
        this.valueMsEpoch_ = 0L;
    }

    @Override // com.google.apps.card.v1.DateTimePickerOrBuilder
    public int getTimezoneOffsetDate() {
        return this.timezoneOffsetDate_;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setTimezoneOffsetDate(int i) {
        this.timezoneOffsetDate_ = i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearTimezoneOffsetDate() {
        this.timezoneOffsetDate_ = 0;
    }

    @Override // com.google.apps.card.v1.DateTimePickerOrBuilder
    public boolean hasOnChangeAction() {
        return (this.bitField0_ & 2) != 0;
    }

    @Override // com.google.apps.card.v1.DateTimePickerOrBuilder
    public Action getOnChangeAction() {
        Action action = this.onChangeAction_;
        return action == null ? Action.getDefaultInstance() : action;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setOnChangeAction(Action action) {
        Objects.requireNonNull(action);
        this.onChangeAction_ = action;
        this.bitField0_ |= 2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void mergeOnChangeAction(Action action) {
        Objects.requireNonNull(action);
        Action action2 = this.onChangeAction_;
        if (action2 != null && action2 != Action.getDefaultInstance()) {
            this.onChangeAction_ = Action.newBuilder(this.onChangeAction_).mergeFrom(action).buildPartial();
        } else {
            this.onChangeAction_ = action;
        }
        this.bitField0_ |= 2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearOnChangeAction() {
        this.onChangeAction_ = null;
        this.bitField0_ &= -3;
    }

    public static DateTimePicker parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
        return (DateTimePicker) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
    }

    public static DateTimePicker parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (DateTimePicker) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
    }

    public static DateTimePicker parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
        return (DateTimePicker) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
    }

    public static DateTimePicker parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (DateTimePicker) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
    }

    public static DateTimePicker parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
        return (DateTimePicker) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
    }

    public static DateTimePicker parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (DateTimePicker) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
    }

    public static DateTimePicker parseFrom(InputStream inputStream) throws IOException {
        return (DateTimePicker) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static DateTimePicker parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (DateTimePicker) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static DateTimePicker parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (DateTimePicker) parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static DateTimePicker parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (DateTimePicker) parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static DateTimePicker parseFrom(CodedInputStream codedInputStream) throws IOException {
        return (DateTimePicker) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
    }

    public static DateTimePicker parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (DateTimePicker) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
    }

    public static Builder newBuilder() {
        return (Builder) DEFAULT_INSTANCE.createBuilder();
    }

    public static Builder newBuilder(DateTimePicker dateTimePicker) {
        return (Builder) DEFAULT_INSTANCE.createBuilder(dateTimePicker);
    }

    public static final class Builder extends GeneratedMessageLite.Builder<DateTimePicker, Builder> implements DateTimePickerOrBuilder {
        /* synthetic */ Builder(AnonymousClass1 anonymousClass1) {
            this();
        }

        private Builder() {
            super(DateTimePicker.DEFAULT_INSTANCE);
        }

        @Override // com.google.apps.card.v1.DateTimePickerOrBuilder
        public String getName() {
            return ((DateTimePicker) this.instance).getName();
        }

        @Override // com.google.apps.card.v1.DateTimePickerOrBuilder
        public ByteString getNameBytes() {
            return ((DateTimePicker) this.instance).getNameBytes();
        }

        public Builder setName(String str) {
            copyOnWrite();
            ((DateTimePicker) this.instance).setName(str);
            return this;
        }

        public Builder clearName() {
            copyOnWrite();
            ((DateTimePicker) this.instance).clearName();
            return this;
        }

        public Builder setNameBytes(ByteString byteString) {
            copyOnWrite();
            ((DateTimePicker) this.instance).setNameBytes(byteString);
            return this;
        }

        @Override // com.google.apps.card.v1.DateTimePickerOrBuilder
        public String getLabel() {
            return ((DateTimePicker) this.instance).getLabel();
        }

        @Override // com.google.apps.card.v1.DateTimePickerOrBuilder
        public ByteString getLabelBytes() {
            return ((DateTimePicker) this.instance).getLabelBytes();
        }

        public Builder setLabel(String str) {
            copyOnWrite();
            ((DateTimePicker) this.instance).setLabel(str);
            return this;
        }

        public Builder clearLabel() {
            copyOnWrite();
            ((DateTimePicker) this.instance).clearLabel();
            return this;
        }

        public Builder setLabelBytes(ByteString byteString) {
            copyOnWrite();
            ((DateTimePicker) this.instance).setLabelBytes(byteString);
            return this;
        }

        @Override // com.google.apps.card.v1.DateTimePickerOrBuilder
        public int getTypeValue() {
            return ((DateTimePicker) this.instance).getTypeValue();
        }

        public Builder setTypeValue(int i) {
            copyOnWrite();
            ((DateTimePicker) this.instance).setTypeValue(i);
            return this;
        }

        @Override // com.google.apps.card.v1.DateTimePickerOrBuilder
        public DateTimePickerType getType() {
            return ((DateTimePicker) this.instance).getType();
        }

        public Builder setType(DateTimePickerType dateTimePickerType) {
            copyOnWrite();
            ((DateTimePicker) this.instance).setType(dateTimePickerType);
            return this;
        }

        public Builder clearType() {
            copyOnWrite();
            ((DateTimePicker) this.instance).clearType();
            return this;
        }

        @Override // com.google.apps.card.v1.DateTimePickerOrBuilder
        public boolean hasValueMsEpoch() {
            return ((DateTimePicker) this.instance).hasValueMsEpoch();
        }

        @Override // com.google.apps.card.v1.DateTimePickerOrBuilder
        public long getValueMsEpoch() {
            return ((DateTimePicker) this.instance).getValueMsEpoch();
        }

        public Builder setValueMsEpoch(long j) {
            copyOnWrite();
            ((DateTimePicker) this.instance).setValueMsEpoch(j);
            return this;
        }

        public Builder clearValueMsEpoch() {
            copyOnWrite();
            ((DateTimePicker) this.instance).clearValueMsEpoch();
            return this;
        }

        @Override // com.google.apps.card.v1.DateTimePickerOrBuilder
        public int getTimezoneOffsetDate() {
            return ((DateTimePicker) this.instance).getTimezoneOffsetDate();
        }

        public Builder setTimezoneOffsetDate(int i) {
            copyOnWrite();
            ((DateTimePicker) this.instance).setTimezoneOffsetDate(i);
            return this;
        }

        public Builder clearTimezoneOffsetDate() {
            copyOnWrite();
            ((DateTimePicker) this.instance).clearTimezoneOffsetDate();
            return this;
        }

        @Override // com.google.apps.card.v1.DateTimePickerOrBuilder
        public boolean hasOnChangeAction() {
            return ((DateTimePicker) this.instance).hasOnChangeAction();
        }

        @Override // com.google.apps.card.v1.DateTimePickerOrBuilder
        public Action getOnChangeAction() {
            return ((DateTimePicker) this.instance).getOnChangeAction();
        }

        public Builder setOnChangeAction(Action action) {
            copyOnWrite();
            ((DateTimePicker) this.instance).setOnChangeAction(action);
            return this;
        }

        public Builder setOnChangeAction(Action.Builder builder) {
            copyOnWrite();
            ((DateTimePicker) this.instance).setOnChangeAction(builder.build());
            return this;
        }

        public Builder mergeOnChangeAction(Action action) {
            copyOnWrite();
            ((DateTimePicker) this.instance).mergeOnChangeAction(action);
            return this;
        }

        public Builder clearOnChangeAction() {
            copyOnWrite();
            ((DateTimePicker) this.instance).clearOnChangeAction();
            return this;
        }
    }

    /* JADX INFO: renamed from: com.google.apps.card.v1.DateTimePicker$1, reason: invalid class name */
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
                return new DateTimePicker();
            case 2:
                return new Builder(anonymousClass1);
            case 3:
                return newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0006\u0000\u0001\u0001\u0006\u0006\u0000\u0000\u0000\u0001Ȉ\u0002Ȉ\u0003\f\u0004ဂ\u0000\u0005\u0004\u0006ဉ\u0001", new Object[]{"bitField0_", "name_", "label_", "type_", "valueMsEpoch_", "timezoneOffsetDate_", "onChangeAction_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                Parser<DateTimePicker> parser = PARSER;
                if (parser != null) {
                    return parser;
                }
                synchronized (DateTimePicker.class) {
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
        DateTimePicker dateTimePicker = new DateTimePicker();
        DEFAULT_INSTANCE = dateTimePicker;
        GeneratedMessageLite.registerDefaultInstance(DateTimePicker.class, dateTimePicker);
    }

    public static DateTimePicker getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static Parser<DateTimePicker> parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }
}
