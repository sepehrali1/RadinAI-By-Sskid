package com.example.data.local;

import androidx.compose.ui.tooling.preview.AndroidUiModes;
import androidx.datastore.preferences.core.Preferences;
import com.google.firebase.firestore.model.Values;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;

/* JADX INFO: compiled from: SafeCollector.common.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0019\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u001c\u0010\u0002\u001a\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0005H\u0096@¢\u0006\u0002\u0010\u0006¨\u0006\u0007¸\u0006\t"}, d2 = {"kotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1", "Lkotlinx/coroutines/flow/Flow;", "collect", "", "collector", "Lkotlinx/coroutines/flow/FlowCollector;", "(Lkotlinx/coroutines/flow/FlowCollector;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx-coroutines-core", "kotlinx/coroutines/flow/FlowKt__EmittersKt$unsafeTransform$$inlined$unsafeFlow$1", "kotlinx/coroutines/flow/FlowKt__TransformKt$map$$inlined$unsafeTransform$1"}, k = 1, mv = {2, 4, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
public final class SettingsPreferences$special$$inlined$map$1 implements Flow<RadinSettings> {
    final /* synthetic */ Flow $this_unsafeTransform$inlined;

    /* JADX INFO: renamed from: com.example.data.local.SettingsPreferences$special$$inlined$map$1$1, reason: invalid class name */
    @Metadata(k = 3, mv = {2, 4, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
    @DebugMetadata(c = "com.example.data.local.SettingsPreferences$special$$inlined$map$1", f = "SettingsPreferences.kt", i = {0, 0, 0}, l = {109}, m = "collect", n = {"collector", "$completion", "$this$unsafeTransform_u24lambda_u240"}, nl = {113}, s = {"L$0", "L$1", "L$2"}, v = 2)
    public static final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        public AnonymousClass1(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return SettingsPreferences$special$$inlined$map$1.this.collect(null, this);
        }
    }

    /* JADX INFO: renamed from: com.example.data.local.SettingsPreferences$special$$inlined$map$1$2, reason: invalid class name */
    /* JADX INFO: compiled from: Emitters.kt */
    @Metadata(k = 3, mv = {2, 4, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
    public static final class AnonymousClass2<T> implements FlowCollector {
        final /* synthetic */ FlowCollector $this_unsafeFlow;

        /* JADX INFO: renamed from: com.example.data.local.SettingsPreferences$special$$inlined$map$1$2$1, reason: invalid class name */
        @Metadata(k = 3, mv = {2, 4, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
        @DebugMetadata(c = "com.example.data.local.SettingsPreferences$special$$inlined$map$1$2", f = "SettingsPreferences.kt", i = {0, 0, 0, 0}, l = {50}, m = "emit", n = {Values.VECTOR_MAP_VECTORS_KEY, "$completion", Values.VECTOR_MAP_VECTORS_KEY, "$this$map_u24lambda_u245"}, nl = {49}, s = {"L$0", "L$1", "L$2", "L$3"}, v = 2)
        public static final class AnonymousClass1 extends ContinuationImpl {
            Object L$0;
            Object L$1;
            Object L$2;
            Object L$3;
            int label;
            /* synthetic */ Object result;

            public AnonymousClass1(Continuation continuation) {
                super(continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                this.result = obj;
                this.label |= Integer.MIN_VALUE;
                return AnonymousClass2.this.emit(null, this);
            }
        }

        public AnonymousClass2(FlowCollector flowCollector) {
            this.$this_unsafeFlow = flowCollector;
        }

        /* JADX WARN: Code duplicated, block: B:7:0x0018  */
        @Override // kotlinx.coroutines.flow.FlowCollector
        public final Object emit(Object obj, Continuation continuation) {
            AnonymousClass1 anonymousClass1;
            if (continuation instanceof AnonymousClass1) {
                anonymousClass1 = (AnonymousClass1) continuation;
                if ((anonymousClass1.label & Integer.MIN_VALUE) != 0) {
                    anonymousClass1.label -= Integer.MIN_VALUE;
                } else {
                    anonymousClass1 = new AnonymousClass1(continuation);
                }
            } else {
                anonymousClass1 = new AnonymousClass1(continuation);
            }
            Object obj2 = anonymousClass1.result;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = anonymousClass1.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj2);
                FlowCollector flowCollector = this.$this_unsafeFlow;
                Preferences preferences = (Preferences) obj;
                String str = (String) preferences.get(SettingsPreferences.Keys.INSTANCE.getTHEME_MODE());
                if (str == null) {
                    str = "dark";
                }
                String str2 = str;
                String str3 = (String) preferences.get(SettingsPreferences.Keys.INSTANCE.getACCENT_ID());
                if (str3 == null) {
                    str3 = "neon_blue";
                }
                String str4 = str3;
                String str5 = (String) preferences.get(SettingsPreferences.Keys.INSTANCE.getLANGUAGE());
                if (str5 == null) {
                    str5 = "fa";
                }
                String str6 = str5;
                Float f = (Float) preferences.get(SettingsPreferences.Keys.INSTANCE.getFONT_SCALE());
                float fFloatValue = f != null ? f.floatValue() : 1.0f;
                String str7 = (String) preferences.get(SettingsPreferences.Keys.INSTANCE.getFONT_CHOICE());
                if (str7 == null) {
                    str7 = "vazirmatn";
                }
                String str8 = (String) preferences.get(SettingsPreferences.Keys.INSTANCE.getBUTTON_STYLE());
                if (str8 == null) {
                    str8 = "pill";
                }
                Float f2 = (Float) preferences.get(SettingsPreferences.Keys.INSTANCE.getPANEL_ALPHA());
                float fFloatValue2 = f2 != null ? f2.floatValue() : 0.96f;
                Boolean bool = (Boolean) preferences.get(SettingsPreferences.Keys.INSTANCE.getANIMATIONS_ENABLED());
                boolean zBooleanValue = bool != null ? bool.booleanValue() : true;
                String str9 = (String) preferences.get(SettingsPreferences.Keys.INSTANCE.getLOGO_STYLE());
                if (str9 == null) {
                    str9 = "panther_neon";
                }
                String str10 = (String) preferences.get(SettingsPreferences.Keys.INSTANCE.getWALLPAPER_URI());
                String str11 = (String) preferences.get(SettingsPreferences.Keys.INSTANCE.getSPEED_MODE());
                if (str11 == null) {
                    str11 = "SMART";
                }
                String str12 = str11;
                String str13 = (String) preferences.get(SettingsPreferences.Keys.INSTANCE.getASSISTANT_NAME());
                if (str13 == null) {
                    str13 = "RADIN BOT";
                }
                String str14 = str13;
                String str15 = (String) preferences.get(SettingsPreferences.Keys.INSTANCE.getRESPONSE_TONE());
                if (str15 == null) {
                    str15 = "professional";
                }
                String str16 = str15;
                String str17 = (String) preferences.get(SettingsPreferences.Keys.INSTANCE.getRESPONSE_LENGTH());
                if (str17 == null) {
                    str17 = "balanced";
                }
                String str18 = str17;
                String str19 = (String) preferences.get(SettingsPreferences.Keys.INSTANCE.getCUSTOM_INSTRUCTIONS());
                if (str19 == null) {
                    str19 = "";
                }
                Boolean bool2 = (Boolean) preferences.get(SettingsPreferences.Keys.INSTANCE.getMEMORY_ENABLED());
                boolean zBooleanValue2 = bool2 != null ? bool2.booleanValue() : true;
                Float f3 = (Float) preferences.get(SettingsPreferences.Keys.INSTANCE.getVOICE_RATE());
                float fFloatValue3 = f3 != null ? f3.floatValue() : 1.0f;
                Float f4 = (Float) preferences.get(SettingsPreferences.Keys.INSTANCE.getVOICE_PITCH());
                float fFloatValue4 = f4 != null ? f4.floatValue() : 1.0f;
                Boolean bool3 = (Boolean) preferences.get(SettingsPreferences.Keys.INSTANCE.getAUTO_SPEAK());
                boolean zBooleanValue3 = bool3 != null ? bool3.booleanValue() : false;
                float f5 = fFloatValue;
                Boolean bool4 = (Boolean) preferences.get(SettingsPreferences.Keys.INSTANCE.getNOTIF_ENABLED());
                boolean zBooleanValue4 = bool4 != null ? bool4.booleanValue() : true;
                Boolean bool5 = (Boolean) preferences.get(SettingsPreferences.Keys.INSTANCE.getNOTIF_MEDIA());
                boolean zBooleanValue5 = bool5 != null ? bool5.booleanValue() : true;
                Boolean bool6 = (Boolean) preferences.get(SettingsPreferences.Keys.INSTANCE.getNOTIF_ERRORS());
                boolean zBooleanValue6 = bool6 != null ? bool6.booleanValue() : true;
                Boolean bool7 = (Boolean) preferences.get(SettingsPreferences.Keys.INSTANCE.getCLOUD_SYNC());
                boolean zBooleanValue7 = bool7 != null ? bool7.booleanValue() : true;
                Integer num = (Integer) preferences.get(SettingsPreferences.Keys.INSTANCE.getTOTAL_CHATS());
                int iIntValue = num != null ? num.intValue() : 0;
                Integer num2 = (Integer) preferences.get(SettingsPreferences.Keys.INSTANCE.getTOTAL_IMAGES());
                int iIntValue2 = num2 != null ? num2.intValue() : 0;
                Integer num3 = (Integer) preferences.get(SettingsPreferences.Keys.INSTANCE.getTOTAL_AUDIO());
                int iIntValue3 = num3 != null ? num3.intValue() : 0;
                Integer num4 = (Integer) preferences.get(SettingsPreferences.Keys.INSTANCE.getTOTAL_VISION());
                int iIntValue4 = num4 != null ? num4.intValue() : 0;
                Integer num5 = (Integer) preferences.get(SettingsPreferences.Keys.INSTANCE.getTOTAL_CHARS());
                int iIntValue5 = num5 != null ? num5.intValue() : 0;
                String str20 = (String) preferences.get(SettingsPreferences.Keys.INSTANCE.getSELECTED_PERSONALITY());
                if (str20 == null) {
                    str20 = "radin_default";
                }
                String str21 = str20;
                Integer num6 = (Integer) preferences.get(SettingsPreferences.Keys.INSTANCE.getACTIVE_MODEL_SLOT());
                int iIntValue6 = num6 != null ? num6.intValue() : 1;
                String str22 = (String) preferences.get(SettingsPreferences.Keys.INSTANCE.getPENDING_REFERRAL());
                RadinSettings radinSettings = new RadinSettings(str2, str4, str6, f5, str7, str8, fFloatValue2, zBooleanValue, str9, str10, str12, str14, str16, str18, str19, zBooleanValue2, fFloatValue3, fFloatValue4, zBooleanValue3, zBooleanValue4, zBooleanValue5, zBooleanValue6, zBooleanValue7, iIntValue, iIntValue2, iIntValue3, iIntValue4, iIntValue5, str21, iIntValue6, str22 == null ? "" : str22);
                anonymousClass1.L$0 = SpillingKt.nullOutSpilledVariable(obj);
                anonymousClass1.L$1 = SpillingKt.nullOutSpilledVariable(anonymousClass1);
                anonymousClass1.L$2 = SpillingKt.nullOutSpilledVariable(obj);
                anonymousClass1.L$3 = SpillingKt.nullOutSpilledVariable(flowCollector);
                anonymousClass1.label = 1;
                if (flowCollector.emit(radinSettings, anonymousClass1) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                Object obj3 = anonymousClass1.L$2;
                Object obj4 = anonymousClass1.L$0;
                ResultKt.throwOnFailure(obj2);
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    @Override // kotlinx.coroutines.flow.Flow
    public Object collect(FlowCollector<? super RadinSettings> flowCollector, Continuation continuation) {
        AnonymousClass1 anonymousClass1;
        if (continuation instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) continuation;
            if ((anonymousClass1.label & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label -= Integer.MIN_VALUE;
            } else {
                anonymousClass1 = new AnonymousClass1(continuation);
            }
        } else {
            anonymousClass1 = new AnonymousClass1(continuation);
        }
        Object obj = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = anonymousClass1.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            Flow flow = this.$this_unsafeTransform$inlined;
            AnonymousClass2 anonymousClass2 = new AnonymousClass2(flowCollector);
            anonymousClass1.L$0 = SpillingKt.nullOutSpilledVariable(flowCollector);
            anonymousClass1.L$1 = SpillingKt.nullOutSpilledVariable(anonymousClass1);
            anonymousClass1.L$2 = SpillingKt.nullOutSpilledVariable(flowCollector);
            anonymousClass1.label = 1;
            if (flow.collect(anonymousClass2, anonymousClass1) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return Unit.INSTANCE;
    }

    public SettingsPreferences$special$$inlined$map$1(Flow flow) {
        this.$this_unsafeTransform$inlined = flow;
    }
}
