package com.google.firebase.firestore.pipeline;

import androidx.compose.ui.tooling.preview.AndroidUiModes;
import com.google.firebase.firestore.UserDataReader;
import com.google.firebase.firestore.core.UserData;
import com.google.firebase.firestore.model.Values;
import com.google.firestore.v1.MapValue;
import com.google.firestore.v1.Value;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.Sequence;
import kotlin.sequences.SequencesKt;

/* JADX INFO: compiled from: stage.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B/\b\u0000\u0012\u001a\u0010\u0002\u001a\u0016\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u00040\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\r\u001a\u00020\u00002\u0006\u0010\u0007\u001a\u00020\bH\u0010¢\u0006\u0002\b\u000eJ\r\u0010\u000f\u001a\u00020\u0005H\u0010¢\u0006\u0002\b\u0010J\u001b\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00130\u00122\u0006\u0010\u0014\u001a\u00020\u0015H\u0010¢\u0006\u0002\b\u0016J&\u0010\u0017\u001a\u00020\u00132\u0014\u0010\u0018\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u00042\u0006\u0010\u0014\u001a\u00020\u0015H\u0002J\"\u0010\u0019\u001a\u00020\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u0014\u001a\u00020\u0015H\u0002J\"\u0010\u001e\u001a\u00020\u00132\b\u0010\u001b\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u0014\u001a\u00020\u0015H\u0002J\u0012\u0010\u001f\u001a\u00020 2\b\u0010\u001b\u001a\u0004\u0018\u00010\u0006H\u0002J\u0013\u0010!\u001a\u00020 2\b\u0010\"\u001a\u0004\u0018\u00010\u0006H\u0096\u0002J\b\u0010#\u001a\u00020$H\u0016R(\u0010\u0002\u001a\u0016\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u00040\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006%"}, d2 = {"Lcom/google/firebase/firestore/pipeline/LiteralsSource;", "Lcom/google/firebase/firestore/pipeline/Stage;", "data", "", "", "", "", Values.RESERVED_REGEX_OPTIONS_KEY, "Lcom/google/firebase/firestore/pipeline/InternalOptions;", "<init>", "(Ljava/util/List;Lcom/google/firebase/firestore/pipeline/InternalOptions;)V", "getData$com_google_firebase_firebase_firestore", "()Ljava/util/List;", "self", "self$com_google_firebase_firebase_firestore", "canonicalId", "canonicalId$com_google_firebase_firebase_firestore", "args", "Lkotlin/sequences/Sequence;", "Lcom/google/firestore/v1/Value;", "userDataReader", "Lcom/google/firebase/firestore/UserDataReader;", "args$com_google_firebase_firebase_firestore", "encodeLiteralDocument", "document", "toLiteralExpression", "Lcom/google/firebase/firestore/pipeline/Expression;", Values.VECTOR_MAP_VECTORS_KEY, "context", "Lcom/google/firebase/firestore/core/UserData$ParseContext;", "parseValue", "containsExpression", "", "equals", "other", "hashCode", "", "com.google.firebase-firebase-firestore"}, k = 1, mv = {2, 1, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
public final class LiteralsSource extends Stage<LiteralsSource> {
    private final List<Map<String, Object>> data;

    public final List<Map<String, Object>> getData$com_google_firebase_firebase_firestore() {
        return this.data;
    }

    public /* synthetic */ LiteralsSource(List list, InternalOptions internalOptions, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(list, (i & 2) != 0 ? InternalOptions.EMPTY : internalOptions);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public LiteralsSource(List<? extends Map<String, ? extends Object>> data, InternalOptions options) {
        super("literals", options, null);
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(options, "options");
        this.data = data;
    }

    @Override // com.google.firebase.firestore.pipeline.Stage
    public LiteralsSource self$com_google_firebase_firebase_firestore(InternalOptions options) {
        Intrinsics.checkNotNullParameter(options, "options");
        return new LiteralsSource(this.data, options);
    }

    @Override // com.google.firebase.firestore.pipeline.Stage
    public String canonicalId$com_google_firebase_firebase_firestore() {
        return "literals()";
    }

    static final Value args$lambda$0(LiteralsSource literalsSource, UserDataReader userDataReader, Map it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return literalsSource.encodeLiteralDocument(it, userDataReader);
    }

    @Override // com.google.firebase.firestore.pipeline.Stage
    public Sequence<Value> args$com_google_firebase_firebase_firestore(final UserDataReader userDataReader) {
        Intrinsics.checkNotNullParameter(userDataReader, "userDataReader");
        return SequencesKt.map(CollectionsKt.asSequence(this.data), new Function1() { // from class: com.google.firebase.firestore.pipeline.LiteralsSource$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return LiteralsSource.args$lambda$0(this.f$0, userDataReader, (Map) obj);
            }
        });
    }

    private final Value encodeLiteralDocument(Map<String, ? extends Object> document, UserDataReader userDataReader) {
        Value value;
        UserData.ParseContext parseContextRootContext = new UserData.ParseAccumulator(UserData.Source.Argument).rootContext();
        MapValue.Builder builderNewBuilder = MapValue.newBuilder();
        for (Map.Entry<String, ? extends Object> entry : document.entrySet()) {
            String key = entry.getKey();
            Object value2 = entry.getValue();
            UserData.ParseContext parseContextChildContext = parseContextRootContext.childContext(key);
            if (containsExpression(value2)) {
                Intrinsics.checkNotNull(parseContextChildContext);
                value = toLiteralExpression(value2, parseContextChildContext, userDataReader).toProto$com_google_firebase_firebase_firestore(userDataReader);
            } else {
                Intrinsics.checkNotNull(parseContextChildContext);
                value = parseValue(value2, parseContextChildContext, userDataReader);
            }
            builderNewBuilder.putFields(key, value);
        }
        Value valueBuild = Value.newBuilder().setMapValue(builderNewBuilder).build();
        Intrinsics.checkNotNullExpressionValue(valueBuild, "build(...)");
        return valueBuild;
    }

    private final Expression toLiteralExpression(Object value, UserData.ParseContext context, UserDataReader userDataReader) {
        if (value instanceof Expression) {
            return (Expression) value;
        }
        int i = 0;
        if ((value instanceof Map) && containsExpression(value)) {
            Expression.Companion companion = Expression.INSTANCE;
            Set<Map.Entry> setEntrySet = ((Map) value).entrySet();
            ArrayList arrayList = new ArrayList();
            for (Map.Entry entry : setEntrySet) {
                Object key = entry.getKey();
                Object value2 = entry.getValue();
                if (!(key instanceof String)) {
                    RuntimeException runtimeExceptionCreateError = context.createError("Maps with non-string keys are not supported");
                    Intrinsics.checkNotNullExpressionValue(runtimeExceptionCreateError, "createError(...)");
                    throw runtimeExceptionCreateError;
                }
                String str = (String) key;
                UserData.ParseContext parseContextChildContext = context.childContext(str);
                Intrinsics.checkNotNullExpressionValue(parseContextChildContext, "childContext(...)");
                CollectionsKt.addAll(arrayList, CollectionsKt.listOf((Object[]) new Expression[]{Expression.INSTANCE.constant(str), toLiteralExpression(value2, parseContextChildContext, userDataReader)}));
            }
            return companion.map$com_google_firebase_firebase_firestore((Expression[]) arrayList.toArray(new Expression[0]));
        }
        if ((value instanceof List) && containsExpression(value)) {
            Expression.Companion companion2 = Expression.INSTANCE;
            Iterable iterable = (Iterable) value;
            ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(iterable, 10));
            for (Object obj : iterable) {
                int i2 = i + 1;
                if (i < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                UserData.ParseContext parseContextChildContext2 = context.childContext(i);
                Intrinsics.checkNotNullExpressionValue(parseContextChildContext2, "childContext(...)");
                arrayList2.add(toLiteralExpression(obj, parseContextChildContext2, userDataReader));
                i = i2;
            }
            return companion2.array(arrayList2);
        }
        return new Expression.Constant(parseValue(value, context, userDataReader));
    }

    private final Value parseValue(Object value, UserData.ParseContext context, UserDataReader userDataReader) {
        Value valueConvertAndParseFieldData = userDataReader.convertAndParseFieldData(value, context);
        if (valueConvertAndParseFieldData != null) {
            return valueConvertAndParseFieldData;
        }
        throw new IllegalStateException("Parsed literal value should not be null.".toString());
    }

    private final boolean containsExpression(Object value) {
        if (value instanceof Expression) {
            return true;
        }
        if (!(value instanceof Map)) {
            if (value instanceof List) {
                Iterable iterable = (Iterable) value;
                if ((iterable instanceof Collection) && ((Collection) iterable).isEmpty()) {
                    return false;
                }
                Iterator it = iterable.iterator();
                while (it.hasNext()) {
                    if (containsExpression(it.next())) {
                        return true;
                    }
                }
            }
            return false;
        }
        Collection collectionValues = ((Map) value).values();
        if ((collectionValues instanceof Collection) && collectionValues.isEmpty()) {
            return false;
        }
        Iterator it2 = collectionValues.iterator();
        while (it2.hasNext()) {
            if (containsExpression(it2.next())) {
                return true;
            }
        }
        return false;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof LiteralsSource)) {
            return false;
        }
        LiteralsSource literalsSource = (LiteralsSource) other;
        if (Intrinsics.areEqual(this.data, literalsSource.data)) {
            return Intrinsics.areEqual(getOptions(), literalsSource.getOptions());
        }
        return false;
    }

    public int hashCode() {
        return (this.data.hashCode() * 31) + getOptions().hashCode();
    }
}
