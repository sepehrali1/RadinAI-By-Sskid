package com.example.viewmodel;

import android.content.Context;
import android.graphics.Bitmap;
import android.net.Uri;
import android.util.Log;
import androidx.compose.material3.ProgressIndicatorKt;
import androidx.compose.ui.tooling.preview.AndroidUiModes;
import androidx.core.app.NotificationCompat;
import androidx.core.view.PointerIconCompat;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelKt;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.viewmodel.CreationExtras;
import androidx.lifecycle.viewmodel.InitializerViewModelFactoryBuilder;
import androidx.window.core.layout.WindowSizeClass;
import com.example.data.local.ConversationDao;
import com.example.data.local.ConversationEntity;
import com.example.data.local.CustomPersonalityDao;
import com.example.data.local.CustomPersonalityEntity;
import com.example.data.local.LibraryDao;
import com.example.data.local.LibraryItemEntity;
import com.example.data.local.MemoryDao;
import com.example.data.local.MemoryEntity;
import com.example.data.local.MessageDao;
import com.example.data.local.MessageEntity;
import com.example.data.local.ProjectDao;
import com.example.data.local.ProjectEntity;
import com.example.data.local.RadinDatabase;
import com.example.data.local.RadinSettings;
import com.example.data.local.SettingsPreferences;
import com.example.data.model.AppScreen;
import com.example.data.model.CloudConversation;
import com.example.data.model.CloudPersonality;
import com.example.data.model.CloudProject;
import com.example.data.model.CloudReferralCode;
import com.example.data.model.CloudServiceLog;
import com.example.data.model.CloudSubscription;
import com.example.data.model.CloudSystemConfig;
import com.example.data.model.DualModelQuotaSnapshot;
import com.example.data.model.LibraryItemType;
import com.example.data.model.ModelSlotStatus;
import com.example.data.model.PendingAttachment;
import com.example.data.model.RadinCreatorIdentity;
import com.example.data.model.RadinPersonalitiesKt;
import com.example.data.model.RadinPersonality;
import com.example.data.model.SpeedMode;
import com.example.data.remote.GeminiEngine;
import com.example.data.remote.ImageAspectOption;
import com.example.data.remote.ImageModelOption;
import com.example.data.remote.ImageSizeOption;
import com.example.data.remote.RadinCloudRepository;
import com.example.data.remote.RadinSubscriptionRepository;
import com.example.util.MediaStorageHelper;
import com.example.util.NotificationHelper;
import com.example.util.ReferralHashUtil;
import com.example.util.TtsController;
import com.google.android.gms.actions.SearchIntents;
import com.google.api.ClientProto;
import com.google.firebase.Timestamp;
import com.google.firebase.ai.type.Content;
import com.google.firebase.firestore.FirebaseFirestoreException;
import io.ktor.http.ContentType;
import io.ktor.http.LinkHeader;
import io.ktor.http.MimesKt;
import java.io.File;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.UUID;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.ranges.RangesKt;
import kotlin.sequences.SequencesKt;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.TimeoutCancellationException;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.SharingStarted;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;
import okhttp3.internal.http.StatusLine;
import okhttp3.internal.ws.RealWebSocket;

/* JADX INFO: compiled from: RadinViewModel.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000Ø\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0014\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\bJ\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u0000 ³\u00022\u00020\u0001:\u0002³\u0002Bc\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u0006\u0010\u000b\u001a\u00020\f\u0012\u0006\u0010\r\u001a\u00020\u000e\u0012\u0006\u0010\u000f\u001a\u00020\u0010\u0012\u0006\u0010\u0011\u001a\u00020\u0012\u0012\u0006\u0010\u0013\u001a\u00020\u0014¢\u0006\u0004\b\u0015\u0010\u0016J\n\u0010 \u0001\u001a\u00030¡\u0001H\u0002J\n\u0010¢\u0001\u001a\u00030¡\u0001H\u0002J\u001c\u0010£\u0001\u001a\u00030¡\u00012\u0007\u0010¤\u0001\u001a\u0002022\t\b\u0002\u0010¥\u0001\u001a\u00020OJ\u0007\u0010¦\u0001\u001a\u00020OJ\b\u0010§\u0001\u001a\u00030¡\u0001J\u0011\u0010¨\u0001\u001a\u00030¡\u00012\u0007\u0010©\u0001\u001a\u00020\u0005J\b\u0010ª\u0001\u001a\u00030¡\u0001J\u0015\u0010«\u0001\u001a\u00030¡\u00012\u000b\b\u0002\u0010¬\u0001\u001a\u0004\u0018\u00010\u0005J\u0011\u0010\u00ad\u0001\u001a\u00030¡\u00012\u0007\u0010®\u0001\u001a\u00020\u0005J\u001a\u0010¯\u0001\u001a\u00030¡\u00012\u0007\u0010°\u0001\u001a\u00020\u00052\u0007\u0010±\u0001\u001a\u00020\u0005J\u0011\u0010²\u0001\u001a\u00030¡\u00012\u0007\u0010°\u0001\u001a\u00020\u0005J\u001c\u0010³\u0001\u001a\u00030¡\u00012\u0007\u0010®\u0001\u001a\u00020\u00052\t\u0010¬\u0001\u001a\u0004\u0018\u00010\u0005J\u0012\u0010´\u0001\u001a\u00030¡\u00012\b\u0010µ\u0001\u001a\u00030¶\u0001J\u0012\u0010·\u0001\u001a\u00030¡\u00012\b\u0010¸\u0001\u001a\u00030¹\u0001J\b\u0010º\u0001\u001a\u00030¡\u0001J\u0011\u0010»\u0001\u001a\u00030¡\u00012\u0007\u0010¼\u0001\u001a\u00020JJ\b\u0010½\u0001\u001a\u00030¡\u0001J\u001b\u0010¾\u0001\u001a\u00030¡\u00012\u0007\u0010¼\u0001\u001a\u00020J2\b\u0010¿\u0001\u001a\u00030À\u0001J\b\u0010Á\u0001\u001a\u00030¡\u0001J\u0010\u0010Â\u0001\u001a\u00020\u0005H\u0082@¢\u0006\u0003\u0010Ã\u0001J\u0011\u0010Ä\u0001\u001a\u00030¡\u00012\u0007\u0010Å\u0001\u001a\u00020\u0005J\b\u0010Æ\u0001\u001a\u00030¡\u0001J8\u0010Ç\u0001\u001a\u00030¡\u00012\u0007\u0010È\u0001\u001a\u00020\u00052\u0007\u0010É\u0001\u001a\u00020\u00052\b\u0010Ê\u0001\u001a\u00030Ë\u00012\b\u0010Ì\u0001\u001a\u00030Í\u00012\b\u0010Î\u0001\u001a\u00030Ï\u0001J-\u0010Ð\u0001\u001a\u00030¡\u00012\u0007\u0010È\u0001\u001a\u00020\u00052\u0007\u0010Ñ\u0001\u001a\u00020\u00052\b\u0010Ò\u0001\u001a\u00030À\u00012\u0007\u0010Ó\u0001\u001a\u00020\u0005J6\u0010Ô\u0001\u001a\u00030¡\u00012\u0007\u0010È\u0001\u001a\u00020\u00052\u0007\u0010Õ\u0001\u001a\u00020\u00052\u0007\u0010Ö\u0001\u001a\u00020\u00052\b\u0010Ò\u0001\u001a\u00030À\u00012\u0007\u0010×\u0001\u001a\u00020OJ\u001b\u0010Ø\u0001\u001a\u00030¡\u00012\b\u0010Ù\u0001\u001a\u00030Ú\u00012\u0007\u0010Û\u0001\u001a\u00020\u0005J\u0012\u0010Ü\u0001\u001a\u00030¡\u00012\b\u0010Ý\u0001\u001a\u00030Ú\u0001J\u001b\u0010Þ\u0001\u001a\u00030¡\u00012\b\u0010Ù\u0001\u001a\u00030Ú\u00012\u0007\u0010ß\u0001\u001a\u00020\u0005J\u001b\u0010à\u0001\u001a\u00030¡\u00012\b\u0010á\u0001\u001a\u00030â\u00012\u0007\u0010ã\u0001\u001a\u00020\u0005J\u0011\u0010ä\u0001\u001a\u00030¡\u00012\u0007\u0010å\u0001\u001a\u00020\u0005J'\u0010æ\u0001\u001a\u00030¡\u00012\u0007\u0010ç\u0001\u001a\u00020\u00052\u0007\u0010è\u0001\u001a\u00020\u00052\u000b\b\u0002\u0010é\u0001\u001a\u0004\u0018\u00010\u0005J\u0011\u0010ê\u0001\u001a\u00030¡\u00012\u0007\u0010¬\u0001\u001a\u00020\u0005J\u0011\u0010ë\u0001\u001a\u00030¡\u00012\u0007\u0010ì\u0001\u001a\u00020\u0005J\u0011\u0010í\u0001\u001a\u00030¡\u00012\u0007\u0010î\u0001\u001a\u00020\u0005J\u0011\u0010ï\u0001\u001a\u00030¡\u00012\u0007\u0010ð\u0001\u001a\u00020DJ\b\u0010ñ\u0001\u001a\u00030¡\u0001J\b\u0010ò\u0001\u001a\u00030¡\u0001J\u001c\u0010ó\u0001\u001a\u00030¡\u00012\u0007\u0010ô\u0001\u001a\u00020\u00052\u0007\u0010õ\u0001\u001a\u00020\u0005H\u0002J\u0013\u0010ö\u0001\u001a\u00030¡\u00012\u0007\u0010õ\u0001\u001a\u00020\u0005H\u0002J\n\u0010÷\u0001\u001a\u00030¡\u0001H\u0002J\n\u0010ø\u0001\u001a\u00030¡\u0001H\u0002J\n\u0010ù\u0001\u001a\u00030¡\u0001H\u0002J\b\u0010ú\u0001\u001a\u00030¡\u0001J\u0011\u0010û\u0001\u001a\u00030¡\u00012\u0007\u0010ü\u0001\u001a\u00020\u0005J\b\u0010ý\u0001\u001a\u00030¡\u0001J\u0012\u0010þ\u0001\u001a\u00030¡\u00012\b\u0010ÿ\u0001\u001a\u00030À\u0001J\u0011\u0010\u0080\u0002\u001a\u00030¡\u00012\u0007\u0010\u0081\u0002\u001a\u00020\u0005J\u0016\u0010\u0082\u0002\u001a\u00030¡\u00012\f\b\u0002\u0010\u0083\u0002\u001a\u0005\u0018\u00010\u0089\u0001J\u009f\u0001\u0010\u0084\u0002\u001a\u00030¡\u00012\t\u0010é\u0001\u001a\u0004\u0018\u00010\u00052\u0007\u0010ç\u0001\u001a\u00020\u00052\u0007\u0010\u0085\u0002\u001a\u00020\u00052\u0007\u0010\u0086\u0002\u001a\u00020\u00052\u0007\u0010\u0087\u0002\u001a\u00020\u00052\u0007\u0010\u0088\u0002\u001a\u00020\u00052\u0007\u0010\u0089\u0002\u001a\u00020\u00052\b\u0010\u008a\u0002\u001a\u00030À\u00012\u0007\u0010\u008b\u0002\u001a\u00020\u00052\u0007\u0010\u008c\u0002\u001a\u00020\u00052\u0007\u0010\u008d\u0002\u001a\u00020\u00052\u0007\u0010\u008e\u0002\u001a\u00020\u00052\u0007\u0010\u008f\u0002\u001a\u00020\u00052\u0007\u0010\u0090\u0002\u001a\u00020\u00052\t\b\u0002\u0010\u0091\u0002\u001a\u00020O2\t\b\u0002\u0010\u0092\u0002\u001a\u00020OJ\u0012\u0010\u0093\u0002\u001a\u00030¡\u00012\b\u0010Ý\u0001\u001a\u00030\u0089\u0001J\u001c\u0010\u0094\u0002\u001a\u00030¡\u00012\u0007\u0010°\u0001\u001a\u00020\u00052\t\b\u0002\u0010\u0091\u0002\u001a\u00020OJ5\u0010\u0095\u0002\u001a\u00030¡\u00012\u0007\u0010\u0096\u0002\u001a\u00020\u00052\u0007\u0010\u0097\u0002\u001a\u00020\u00052\u0007\u0010\u0098\u0002\u001a\u00020\u00052\u0007\u0010\u0099\u0002\u001a\u00020x2\u0007\u0010\u009a\u0002\u001a\u00020OJ\u0011\u0010\u009b\u0002\u001a\u00030¡\u00012\u0007\u0010\u009c\u0002\u001a\u00020\u007fJ5\u0010\u009d\u0002\u001a\u00030¡\u00012\u0007\u0010ü\u0001\u001a\u00020\u00052\u0007\u0010ß\u0001\u001a\u00020\u00052\u0007\u0010\u009e\u0002\u001a\u00020\u00052\u0007\u0010\u009f\u0002\u001a\u00020\u00052\u0007\u0010 \u0002\u001a\u00020xJ\u001a\u0010¡\u0002\u001a\u00030¡\u00012\u0007\u0010¢\u0002\u001a\u00020\u00052\u0007\u0010£\u0002\u001a\u00020OJ\u0011\u0010¤\u0002\u001a\u00030¡\u00012\u0007\u0010¢\u0002\u001a\u00020\u0005J\u0011\u0010¥\u0002\u001a\u00030¡\u00012\u0007\u0010¦\u0002\u001a\u00020\u0005J1\u0010§\u0002\u001a\u00030\u0086\u00012\t\u0010¨\u0002\u001a\u0004\u0018\u00010{2\u0007\u0010©\u0002\u001a\u00020\u007f2\b\u0010ª\u0002\u001a\u00030À\u00012\u0007\u0010«\u0002\u001a\u00020xH\u0002J\u000f\u0010¬\u0002\u001a\u00030\u0089\u0001*\u00030\u00ad\u0002H\u0002J!\u0010®\u0002\u001a\u00030\u00ad\u0002*\u00030¯\u00022\u0007\u0010°\u0002\u001a\u00020O2\u0007\u0010±\u0002\u001a\u00020\u0005H\u0002J\n\u0010²\u0002\u001a\u00030¡\u0001H\u0014R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0007\u001a\u0004\u0018\u00010\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\b\u001a\u0004\u0018\u00010\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\u000b\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\u000f\u001a\u00020\u0010¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0011\u0010\u0011\u001a\u00020\u0012¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u0011\u0010\u0013\u001a\u00020\u0014¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001eR\u000e\u0010\u001f\u001a\u00020 X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010!\u001a\u00020\"X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010#\u001a\u00020$X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010%\u001a\u00020&X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010'\u001a\u00020(X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010)\u001a\u00020*X\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010+\u001a\b\u0012\u0004\u0012\u00020-0,¢\u0006\b\n\u0000\u001a\u0004\b.\u0010/R\u0014\u00100\u001a\b\u0012\u0004\u0012\u00020201X\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u00103\u001a\b\u0012\u0004\u0012\u0002020,¢\u0006\b\n\u0000\u001a\u0004\b4\u0010/R\u001a\u00105\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u0002020601X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u00107\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000501X\u0082\u0004¢\u0006\u0002\n\u0000R\u0019\u00108\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050,¢\u0006\b\n\u0000\u001a\u0004\b9\u0010/R\u0016\u0010:\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000501X\u0082\u0004¢\u0006\u0002\n\u0000R\u0019\u0010;\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050,¢\u0006\b\n\u0000\u001a\u0004\b<\u0010/R\u001d\u0010=\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020>060,¢\u0006\b\n\u0000\u001a\u0004\b?\u0010/R\u001d\u0010@\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020A060,¢\u0006\b\n\u0000\u001a\u0004\bB\u0010/R\u001d\u0010C\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020D060,¢\u0006\b\n\u0000\u001a\u0004\bE\u0010/R\u001d\u0010F\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020G060,¢\u0006\b\n\u0000\u001a\u0004\bH\u0010/R#\u0010I\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020J060,¢\u0006\u000e\n\u0000\u0012\u0004\bK\u0010L\u001a\u0004\bM\u0010/R\u0014\u0010N\u001a\b\u0012\u0004\u0012\u00020O01X\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010P\u001a\b\u0012\u0004\u0012\u00020O0,¢\u0006\b\n\u0000\u001a\u0004\bP\u0010/R\u0014\u0010Q\u001a\b\u0012\u0004\u0012\u00020\u000501X\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010R\u001a\b\u0012\u0004\u0012\u00020\u00050,¢\u0006\b\n\u0000\u001a\u0004\bS\u0010/R\u0016\u0010T\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000501X\u0082\u0004¢\u0006\u0002\n\u0000R\u0019\u0010U\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050,¢\u0006\b\n\u0000\u001a\u0004\bV\u0010/R\u0016\u0010W\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010X01X\u0082\u0004¢\u0006\u0002\n\u0000R\u0019\u0010Y\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010X0,¢\u0006\b\n\u0000\u001a\u0004\bZ\u0010/R\u0016\u0010[\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010J01X\u0082\u0004¢\u0006\u0002\n\u0000R\u0019\u0010\\\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010J0,¢\u0006\b\n\u0000\u001a\u0004\b]\u0010/R\u0016\u0010^\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000501X\u0082\u0004¢\u0006\u0002\n\u0000R\u0019\u0010_\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050,¢\u0006\b\n\u0000\u001a\u0004\b`\u0010/R\u0014\u0010a\u001a\b\u0012\u0004\u0012\u00020b01X\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010c\u001a\b\u0012\u0004\u0012\u00020b0,¢\u0006\b\n\u0000\u001a\u0004\bd\u0010/R\u0014\u0010e\u001a\b\u0012\u0004\u0012\u00020b01X\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010f\u001a\b\u0012\u0004\u0012\u00020b0,¢\u0006\b\n\u0000\u001a\u0004\bg\u0010/R\u0014\u0010h\u001a\b\u0012\u0004\u0012\u00020b01X\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010i\u001a\b\u0012\u0004\u0012\u00020b0,¢\u0006\b\n\u0000\u001a\u0004\bj\u0010/R\u0014\u0010k\u001a\b\u0012\u0004\u0012\u00020b01X\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010l\u001a\b\u0012\u0004\u0012\u00020b0,¢\u0006\b\n\u0000\u001a\u0004\bm\u0010/R\u0014\u0010n\u001a\b\u0012\u0004\u0012\u00020b01X\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010o\u001a\b\u0012\u0004\u0012\u00020b0,¢\u0006\b\n\u0000\u001a\u0004\bp\u0010/R\u0014\u0010q\u001a\b\u0012\u0004\u0012\u00020b01X\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010r\u001a\b\u0012\u0004\u0012\u00020b0,¢\u0006\b\n\u0000\u001a\u0004\bs\u0010/R\u0014\u0010t\u001a\b\u0012\u0004\u0012\u00020\u000501X\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010u\u001a\b\u0012\u0004\u0012\u00020\u00050,¢\u0006\b\n\u0000\u001a\u0004\bv\u0010/R\u0014\u0010w\u001a\b\u0012\u0004\u0012\u00020x01X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010y\u001a\b\u0012\u0004\u0012\u00020x01X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010z\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010{01X\u0082\u0004¢\u0006\u0002\n\u0000R\u0019\u0010|\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010{0,¢\u0006\b\n\u0000\u001a\u0004\b}\u0010/R\u0014\u0010~\u001a\b\u0012\u0004\u0012\u00020\u007f01X\u0082\u0004¢\u0006\u0002\n\u0000R\u0019\u0010\u0080\u0001\u001a\b\u0012\u0004\u0012\u00020\u007f0,¢\u0006\t\n\u0000\u001a\u0005\b\u0081\u0001\u0010/R\u0017\u0010\u0082\u0001\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000501X\u0082\u0004¢\u0006\u0002\n\u0000R\u001b\u0010\u0083\u0001\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050,¢\u0006\t\n\u0000\u001a\u0005\b\u0084\u0001\u0010/R\u001a\u0010\u0085\u0001\u001a\t\u0012\u0005\u0012\u00030\u0086\u00010,¢\u0006\t\n\u0000\u001a\u0005\b\u0087\u0001\u0010/R \u0010\u0088\u0001\u001a\u000f\u0012\u000b\u0012\t\u0012\u0005\u0012\u00030\u0089\u0001060,¢\u0006\t\n\u0000\u001a\u0005\b\u008a\u0001\u0010/R \u0010\u008b\u0001\u001a\u000f\u0012\u000b\u0012\t\u0012\u0005\u0012\u00030\u0089\u0001060,¢\u0006\t\n\u0000\u001a\u0005\b\u008c\u0001\u0010/R\u001a\u0010\u008d\u0001\u001a\t\u0012\u0005\u0012\u00030\u0089\u00010,¢\u0006\t\n\u0000\u001a\u0005\b\u008e\u0001\u0010/R\u0018\u0010\u008f\u0001\u001a\u000b\u0012\u0007\u0012\u0005\u0018\u00010\u0089\u000101X\u0082\u0004¢\u0006\u0002\n\u0000R\u001c\u0010\u0090\u0001\u001a\u000b\u0012\u0007\u0012\u0005\u0018\u00010\u0089\u00010,¢\u0006\t\n\u0000\u001a\u0005\b\u0091\u0001\u0010/R\u001b\u0010\u0092\u0001\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020{0601X\u0082\u0004¢\u0006\u0002\n\u0000R\u001f\u0010\u0093\u0001\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020{060,¢\u0006\t\n\u0000\u001a\u0005\b\u0094\u0001\u0010/R\u001c\u0010\u0095\u0001\u001a\u000f\u0012\u000b\u0012\t\u0012\u0005\u0012\u00030\u0096\u00010601X\u0082\u0004¢\u0006\u0002\n\u0000R \u0010\u0097\u0001\u001a\u000f\u0012\u000b\u0012\t\u0012\u0005\u0012\u00030\u0096\u0001060,¢\u0006\t\n\u0000\u001a\u0005\b\u0098\u0001\u0010/R\u001c\u0010\u0099\u0001\u001a\u000f\u0012\u000b\u0012\t\u0012\u0005\u0012\u00030\u009a\u00010601X\u0082\u0004¢\u0006\u0002\n\u0000R \u0010\u009b\u0001\u001a\u000f\u0012\u000b\u0012\t\u0012\u0005\u0012\u00030\u009a\u0001060,¢\u0006\t\n\u0000\u001a\u0005\b\u009c\u0001\u0010/R\u000f\u0010\u009d\u0001\u001a\u00020OX\u0082\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\u009e\u0001\u001a\u0005\u0018\u00010\u009f\u0001X\u0082\u000e¢\u0006\u0002\n\u0000Ê\u0001\u000e\bµ\u0002\u0012\t\b¶\u0002\u0012\u0004\b\u0003\u0010\u0000¨\u0006´\u0002"}, d2 = {"Lcom/example/viewmodel/RadinViewModel;", "Landroidx/lifecycle/ViewModel;", "appContext", "Landroid/content/Context;", "userId", "", "userDisplayName", "userEmail", "userPhotoUrl", "db", "Lcom/example/data/local/RadinDatabase;", "settingsPrefs", "Lcom/example/data/local/SettingsPreferences;", "cloudRepo", "Lcom/example/data/remote/RadinCloudRepository;", "subRepo", "Lcom/example/data/remote/RadinSubscriptionRepository;", "gemini", "Lcom/example/data/remote/GeminiEngine;", "tts", "Lcom/example/util/TtsController;", "<init>", "(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/example/data/local/RadinDatabase;Lcom/example/data/local/SettingsPreferences;Lcom/example/data/remote/RadinCloudRepository;Lcom/example/data/remote/RadinSubscriptionRepository;Lcom/example/data/remote/GeminiEngine;Lcom/example/util/TtsController;)V", "getSettingsPrefs", "()Lcom/example/data/local/SettingsPreferences;", "getSubRepo", "()Lcom/example/data/remote/RadinSubscriptionRepository;", "getGemini", "()Lcom/example/data/remote/GeminiEngine;", "getTts", "()Lcom/example/util/TtsController;", "conversationDao", "Lcom/example/data/local/ConversationDao;", "messageDao", "Lcom/example/data/local/MessageDao;", "projectDao", "Lcom/example/data/local/ProjectDao;", "libraryDao", "Lcom/example/data/local/LibraryDao;", "memoryDao", "Lcom/example/data/local/MemoryDao;", "customPersonalityDao", "Lcom/example/data/local/CustomPersonalityDao;", "settings", "Lkotlinx/coroutines/flow/StateFlow;", "Lcom/example/data/local/RadinSettings;", "getSettings", "()Lkotlinx/coroutines/flow/StateFlow;", "_currentScreen", "Lkotlinx/coroutines/flow/MutableStateFlow;", "Lcom/example/data/model/AppScreen;", "currentScreen", "getCurrentScreen", "_screenHistory", "", "_activeConversationId", "activeConversationId", "getActiveConversationId", "_activeProjectId", "activeProjectId", "getActiveProjectId", "conversations", "Lcom/example/data/local/ConversationEntity;", "getConversations", "projects", "Lcom/example/data/local/ProjectEntity;", "getProjects", "libraryItems", "Lcom/example/data/local/LibraryItemEntity;", "getLibraryItems", "memories", "Lcom/example/data/local/MemoryEntity;", "getMemories", "messages", "Lcom/example/data/local/MessageEntity;", "getMessages$annotations", "()V", "getMessages", "_isGenerating", "", "isGenerating", "_streamingText", "streamingText", "getStreamingText", "_chatError", "chatError", "getChatError", "_pendingAttachment", "Lcom/example/data/model/PendingAttachment;", "pendingAttachment", "getPendingAttachment", "_editingMessage", "editingMessage", "getEditingMessage", "_toastMessage", "toastMessage", "getToastMessage", "_imageGenState", "Lcom/example/viewmodel/ToolResultState;", "imageGenState", "getImageGenState", "_videoPlanState", "videoPlanState", "getVideoPlanState", "_musicPlanState", "musicPlanState", "getMusicPlanState", "_visionState", "visionState", "getVisionState", "_enhanceState", "enhanceState", "getEnhanceState", "_webSearchState", "webSearchState", "getWebSearchState", "_cloudSyncStatus", "cloudSyncStatus", "getCloudSyncStatus", "_serverTimeOffsetMs", "", "_serverTickMs", "_subscription", "Lcom/example/data/model/CloudSubscription;", "subscription", "getSubscription", "_systemConfig", "Lcom/example/data/model/CloudSystemConfig;", "systemConfig", "getSystemConfig", "_referralStatusMessage", "referralStatusMessage", "getReferralStatusMessage", "dualQuota", "Lcom/example/data/model/DualModelQuotaSnapshot;", "getDualQuota", "customPersonalities", "Lcom/example/data/model/RadinPersonality;", "getCustomPersonalities", "allPersonalities", "getAllPersonalities", "activePersonality", "getActivePersonality", "_editingPersonality", "editingPersonality", "getEditingPersonality", "_adminUsers", "adminUsers", "getAdminUsers", "_adminReferralCodes", "Lcom/example/data/model/CloudReferralCode;", "adminReferralCodes", "getAdminReferralCodes", "_adminServiceLogs", "Lcom/example/data/model/CloudServiceLog;", "adminServiceLogs", "getAdminServiceLogs", "adminObserversStarted", "chatJob", "Lkotlinx/coroutines/Job;", "syncProfileToCloud", "", "observeCloudData", "navigateTo", "screen", "resetStack", "navigateBack", "clearToast", "showToast", NotificationCompat.CATEGORY_MESSAGE, "clearChatError", "startNewChat", "projectId", "openConversation", "conversationId", "renameConversation", "id", "newTitle", "deleteConversation", "assignConversationProject", "setSpeedMode", "mode", "Lcom/example/data/model/SpeedMode;", "attachFile", "uri", "Landroid/net/Uri;", "clearAttachment", "startEditingMessage", ContentType.Message.TYPE, "cancelEditingMessage", "toggleReaction", "target", "", "stopGeneration", "buildSystemInstruction", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "sendMessage", "rawPrompt", "regenerateLastResponse", "generateImage", "prompt", "stylePreset", "modelOption", "Lcom/example/data/remote/ImageModelOption;", "aspectOption", "Lcom/example/data/remote/ImageAspectOption;", "sizeOption", "Lcom/example/data/remote/ImageSizeOption;", "generateVideoStoryboard", "style", "durationSeconds", "aspectRatio", "generateMusicPlan", "genre", "mood", "instrumentalOnly", "analyzeImage", "bitmap", "Landroid/graphics/Bitmap;", "question", "runAiSuperRestore", "source", "saveEnhancedToLibrary", "label", "recordAudioExportToLibrary", "file", "Ljava/io/File;", "textPreview", "runWebResearch", SearchIntents.EXTRA_QUERY, "createOrUpdateProject", "name", "description", "existingId", "deleteProject", "addMemory", "content", "deleteMemory", "memoryId", "deleteLibraryItem", "item", "clearAllHistory", "clearAllLibrary", "notifyMediaDone", LinkHeader.Parameters.Title, "body", "notifyIfError", "startServerClockTicker", "bootstrapSubscriptionAndV2", "startAdminObservers", "refreshSubscriptionSync", "redeemReferralCode", "rawCode", "clearReferralStatus", "selectModelSlot", "slot", "selectPersonality", "personalityId", "openPersonalityEditor", "existing", "saveCustomPersonality", "nameFa", "shortDesc", "category", "tone", "responseLength", "formality", "writingStyle", "systemPrompt", "languagePref", "colorHex", "secondaryColorHex", "iconKey", "isGlobalAdmin", "selectAfterSave", "duplicatePersonality", "deleteCustomPersonality", "adminUpdateUser", "targetUserId", "role", "plan", "trialExtendedDays", "resetCooldowns", "adminSaveSystemConfig", "config", "adminCreateReferral", "grantsRole", "grantsPlan", "maxUses", "adminToggleReferral", "codeHash", "active", "adminDeleteReferral", "adminDeleteLog", "logId", "computeQuotaSnapshot", "sub", "cfg", "preferredSlot", "serverNowMs", "toDomain", "Lcom/example/data/local/CustomPersonalityEntity;", "toEntity", "Lcom/example/data/model/CloudPersonality;", "isGlobal", "fallbackUid", "onCleared", "Companion", "app", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"}, k = 1, mv = {2, 4, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
public final class RadinViewModel extends ViewModel {
    private final MutableStateFlow<String> _activeConversationId;
    private final MutableStateFlow<String> _activeProjectId;
    private final MutableStateFlow<List<CloudReferralCode>> _adminReferralCodes;
    private final MutableStateFlow<List<CloudServiceLog>> _adminServiceLogs;
    private final MutableStateFlow<List<CloudSubscription>> _adminUsers;
    private final MutableStateFlow<String> _chatError;
    private final MutableStateFlow<String> _cloudSyncStatus;
    private final MutableStateFlow<AppScreen> _currentScreen;
    private final MutableStateFlow<MessageEntity> _editingMessage;
    private final MutableStateFlow<RadinPersonality> _editingPersonality;
    private final MutableStateFlow<ToolResultState> _enhanceState;
    private final MutableStateFlow<ToolResultState> _imageGenState;
    private final MutableStateFlow<Boolean> _isGenerating;
    private final MutableStateFlow<ToolResultState> _musicPlanState;
    private final MutableStateFlow<PendingAttachment> _pendingAttachment;
    private final MutableStateFlow<String> _referralStatusMessage;
    private final MutableStateFlow<List<AppScreen>> _screenHistory;
    private final MutableStateFlow<Long> _serverTickMs;
    private final MutableStateFlow<Long> _serverTimeOffsetMs;
    private final MutableStateFlow<String> _streamingText;
    private final MutableStateFlow<CloudSubscription> _subscription;
    private final MutableStateFlow<CloudSystemConfig> _systemConfig;
    private final MutableStateFlow<String> _toastMessage;
    private final MutableStateFlow<ToolResultState> _videoPlanState;
    private final MutableStateFlow<ToolResultState> _visionState;
    private final MutableStateFlow<ToolResultState> _webSearchState;
    private final StateFlow<String> activeConversationId;
    private final StateFlow<RadinPersonality> activePersonality;
    private final StateFlow<String> activeProjectId;
    private boolean adminObserversStarted;
    private final StateFlow<List<CloudReferralCode>> adminReferralCodes;
    private final StateFlow<List<CloudServiceLog>> adminServiceLogs;
    private final StateFlow<List<CloudSubscription>> adminUsers;
    private final StateFlow<List<RadinPersonality>> allPersonalities;
    private final Context appContext;
    private final StateFlow<String> chatError;
    private Job chatJob;
    private final RadinCloudRepository cloudRepo;
    private final StateFlow<String> cloudSyncStatus;
    private final ConversationDao conversationDao;
    private final StateFlow<List<ConversationEntity>> conversations;
    private final StateFlow<AppScreen> currentScreen;
    private final StateFlow<List<RadinPersonality>> customPersonalities;
    private final CustomPersonalityDao customPersonalityDao;
    private final RadinDatabase db;
    private final StateFlow<DualModelQuotaSnapshot> dualQuota;
    private final StateFlow<MessageEntity> editingMessage;
    private final StateFlow<RadinPersonality> editingPersonality;
    private final StateFlow<ToolResultState> enhanceState;
    private final GeminiEngine gemini;
    private final StateFlow<ToolResultState> imageGenState;
    private final StateFlow<Boolean> isGenerating;
    private final LibraryDao libraryDao;
    private final StateFlow<List<LibraryItemEntity>> libraryItems;
    private final StateFlow<List<MemoryEntity>> memories;
    private final MemoryDao memoryDao;
    private final MessageDao messageDao;
    private final StateFlow<List<MessageEntity>> messages;
    private final StateFlow<ToolResultState> musicPlanState;
    private final StateFlow<PendingAttachment> pendingAttachment;
    private final ProjectDao projectDao;
    private final StateFlow<List<ProjectEntity>> projects;
    private final StateFlow<String> referralStatusMessage;
    private final StateFlow<RadinSettings> settings;
    private final SettingsPreferences settingsPrefs;
    private final StateFlow<String> streamingText;
    private final RadinSubscriptionRepository subRepo;
    private final StateFlow<CloudSubscription> subscription;
    private final StateFlow<CloudSystemConfig> systemConfig;
    private final StateFlow<String> toastMessage;
    private final TtsController tts;
    private final String userDisplayName;
    private final String userEmail;
    private final String userId;
    private final String userPhotoUrl;
    private final StateFlow<ToolResultState> videoPlanState;
    private final StateFlow<ToolResultState> visionState;
    private final StateFlow<ToolResultState> webSearchState;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    /* JADX INFO: renamed from: com.example.viewmodel.RadinViewModel$buildSystemInstruction$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: RadinViewModel.kt */
    @Metadata(k = 3, mv = {2, 4, 0}, xi = 560)
    @DebugMetadata(c = "com.example.viewmodel.RadinViewModel", f = "RadinViewModel.kt", i = {0, 0, 0, 0, 0, 0}, l = {505}, m = "buildSystemInstruction", n = {"s", "persona", "cfg", "officialCreatorReply", "creatorName", "creatorTelegram"}, nl = {1571}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$5"}, v = 2)
    static final class C05171 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        int label;
        /* synthetic */ Object result;

        C05171(Continuation<? super C05171> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return RadinViewModel.this.buildSystemInstruction(this);
        }
    }

    public static /* synthetic */ void getMessages$annotations() {
    }

    public RadinViewModel(Context appContext, String userId, String userDisplayName, String str, String str2, RadinDatabase db, SettingsPreferences settingsPrefs, RadinCloudRepository cloudRepo, RadinSubscriptionRepository subRepo, GeminiEngine gemini, TtsController tts) {
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        Intrinsics.checkNotNullParameter(userId, "userId");
        Intrinsics.checkNotNullParameter(userDisplayName, "userDisplayName");
        Intrinsics.checkNotNullParameter(db, "db");
        Intrinsics.checkNotNullParameter(settingsPrefs, "settingsPrefs");
        Intrinsics.checkNotNullParameter(cloudRepo, "cloudRepo");
        Intrinsics.checkNotNullParameter(subRepo, "subRepo");
        Intrinsics.checkNotNullParameter(gemini, "gemini");
        Intrinsics.checkNotNullParameter(tts, "tts");
        this.appContext = appContext;
        this.userId = userId;
        this.userDisplayName = userDisplayName;
        this.userEmail = str;
        this.userPhotoUrl = str2;
        this.db = db;
        this.settingsPrefs = settingsPrefs;
        this.cloudRepo = cloudRepo;
        this.subRepo = subRepo;
        this.gemini = gemini;
        this.tts = tts;
        ConversationDao conversationDao = db.conversationDao();
        this.conversationDao = conversationDao;
        this.messageDao = db.messageDao();
        ProjectDao projectDao = db.projectDao();
        this.projectDao = projectDao;
        LibraryDao libraryDao = db.libraryDao();
        this.libraryDao = libraryDao;
        MemoryDao memoryDao = db.memoryDao();
        this.memoryDao = memoryDao;
        CustomPersonalityDao customPersonalityDao = db.customPersonalityDao();
        this.customPersonalityDao = customPersonalityDao;
        RadinViewModel radinViewModel = this;
        StateFlow<RadinSettings> stateFlowStateIn = FlowKt.stateIn(settingsPrefs.getSettingsFlow(), ViewModelKt.getViewModelScope(radinViewModel), SharingStarted.INSTANCE.getEagerly(), new RadinSettings(null, null, null, 0.0f, null, null, 0.0f, false, null, null, null, null, null, null, null, false, 0.0f, 0.0f, false, false, false, false, false, 0, 0, 0, 0, 0, null, 0, null, Integer.MAX_VALUE, null));
        this.settings = stateFlowStateIn;
        MutableStateFlow<AppScreen> MutableStateFlow = StateFlowKt.MutableStateFlow(AppScreen.CHAT);
        this._currentScreen = MutableStateFlow;
        this.currentScreen = FlowKt.asStateFlow(MutableStateFlow);
        this._screenHistory = StateFlowKt.MutableStateFlow(CollectionsKt.emptyList());
        MutableStateFlow<String> MutableStateFlow2 = StateFlowKt.MutableStateFlow(null);
        this._activeConversationId = MutableStateFlow2;
        this.activeConversationId = FlowKt.asStateFlow(MutableStateFlow2);
        MutableStateFlow<String> MutableStateFlow3 = StateFlowKt.MutableStateFlow(null);
        this._activeProjectId = MutableStateFlow3;
        this.activeProjectId = FlowKt.asStateFlow(MutableStateFlow3);
        this.conversations = FlowKt.stateIn(conversationDao.observeConversations(userId), ViewModelKt.getViewModelScope(radinViewModel), SharingStarted.Companion.WhileSubscribed$default(SharingStarted.INSTANCE, 5000L, 0L, 2, null), CollectionsKt.emptyList());
        this.projects = FlowKt.stateIn(projectDao.observeProjects(userId), ViewModelKt.getViewModelScope(radinViewModel), SharingStarted.Companion.WhileSubscribed$default(SharingStarted.INSTANCE, 5000L, 0L, 2, null), CollectionsKt.emptyList());
        this.libraryItems = FlowKt.stateIn(libraryDao.observeItems(userId), ViewModelKt.getViewModelScope(radinViewModel), SharingStarted.Companion.WhileSubscribed$default(SharingStarted.INSTANCE, 5000L, 0L, 2, null), CollectionsKt.emptyList());
        this.memories = FlowKt.stateIn(memoryDao.observeMemories(userId), ViewModelKt.getViewModelScope(radinViewModel), SharingStarted.Companion.WhileSubscribed$default(SharingStarted.INSTANCE, 5000L, 0L, 2, null), CollectionsKt.emptyList());
        this.messages = FlowKt.stateIn(FlowKt.transformLatest(MutableStateFlow2, new RadinViewModel$special$$inlined$flatMapLatest$1(null, this)), ViewModelKt.getViewModelScope(radinViewModel), SharingStarted.Companion.WhileSubscribed$default(SharingStarted.INSTANCE, 5000L, 0L, 2, null), CollectionsKt.emptyList());
        MutableStateFlow<Boolean> MutableStateFlow4 = StateFlowKt.MutableStateFlow(false);
        this._isGenerating = MutableStateFlow4;
        this.isGenerating = FlowKt.asStateFlow(MutableStateFlow4);
        MutableStateFlow<String> MutableStateFlow5 = StateFlowKt.MutableStateFlow("");
        this._streamingText = MutableStateFlow5;
        this.streamingText = FlowKt.asStateFlow(MutableStateFlow5);
        MutableStateFlow<String> MutableStateFlow6 = StateFlowKt.MutableStateFlow(null);
        this._chatError = MutableStateFlow6;
        this.chatError = FlowKt.asStateFlow(MutableStateFlow6);
        MutableStateFlow<PendingAttachment> MutableStateFlow7 = StateFlowKt.MutableStateFlow(null);
        this._pendingAttachment = MutableStateFlow7;
        this.pendingAttachment = FlowKt.asStateFlow(MutableStateFlow7);
        MutableStateFlow<MessageEntity> MutableStateFlow8 = StateFlowKt.MutableStateFlow(null);
        this._editingMessage = MutableStateFlow8;
        this.editingMessage = FlowKt.asStateFlow(MutableStateFlow8);
        MutableStateFlow<String> MutableStateFlow9 = StateFlowKt.MutableStateFlow(null);
        this._toastMessage = MutableStateFlow9;
        this.toastMessage = FlowKt.asStateFlow(MutableStateFlow9);
        MutableStateFlow<ToolResultState> MutableStateFlow10 = StateFlowKt.MutableStateFlow(ToolResultState.Idle.INSTANCE);
        this._imageGenState = MutableStateFlow10;
        this.imageGenState = FlowKt.asStateFlow(MutableStateFlow10);
        MutableStateFlow<ToolResultState> MutableStateFlow11 = StateFlowKt.MutableStateFlow(ToolResultState.Idle.INSTANCE);
        this._videoPlanState = MutableStateFlow11;
        this.videoPlanState = FlowKt.asStateFlow(MutableStateFlow11);
        MutableStateFlow<ToolResultState> MutableStateFlow12 = StateFlowKt.MutableStateFlow(ToolResultState.Idle.INSTANCE);
        this._musicPlanState = MutableStateFlow12;
        this.musicPlanState = FlowKt.asStateFlow(MutableStateFlow12);
        MutableStateFlow<ToolResultState> MutableStateFlow13 = StateFlowKt.MutableStateFlow(ToolResultState.Idle.INSTANCE);
        this._visionState = MutableStateFlow13;
        this.visionState = FlowKt.asStateFlow(MutableStateFlow13);
        MutableStateFlow<ToolResultState> MutableStateFlow14 = StateFlowKt.MutableStateFlow(ToolResultState.Idle.INSTANCE);
        this._enhanceState = MutableStateFlow14;
        this.enhanceState = FlowKt.asStateFlow(MutableStateFlow14);
        MutableStateFlow<ToolResultState> MutableStateFlow15 = StateFlowKt.MutableStateFlow(ToolResultState.Idle.INSTANCE);
        this._webSearchState = MutableStateFlow15;
        this.webSearchState = FlowKt.asStateFlow(MutableStateFlow15);
        MutableStateFlow<String> MutableStateFlow16 = StateFlowKt.MutableStateFlow("Synced");
        this._cloudSyncStatus = MutableStateFlow16;
        this.cloudSyncStatus = FlowKt.asStateFlow(MutableStateFlow16);
        this._serverTimeOffsetMs = StateFlowKt.MutableStateFlow(0L);
        MutableStateFlow<Long> MutableStateFlow17 = StateFlowKt.MutableStateFlow(Long.valueOf(System.currentTimeMillis()));
        this._serverTickMs = MutableStateFlow17;
        MutableStateFlow<CloudSubscription> MutableStateFlow18 = StateFlowKt.MutableStateFlow(null);
        this._subscription = MutableStateFlow18;
        this.subscription = FlowKt.asStateFlow(MutableStateFlow18);
        MutableStateFlow<CloudSystemConfig> MutableStateFlow19 = StateFlowKt.MutableStateFlow(new CloudSystemConfig(null, null, null, 0L, null, null, 0L, 0L, 0L, null, null, null, null, 8191, null));
        this._systemConfig = MutableStateFlow19;
        this.systemConfig = FlowKt.asStateFlow(MutableStateFlow19);
        MutableStateFlow<String> MutableStateFlow20 = StateFlowKt.MutableStateFlow(null);
        this._referralStatusMessage = MutableStateFlow20;
        this.referralStatusMessage = FlowKt.asStateFlow(MutableStateFlow20);
        this.dualQuota = FlowKt.stateIn(FlowKt.combine(MutableStateFlow18, MutableStateFlow19, stateFlowStateIn, MutableStateFlow17, new RadinViewModel$dualQuota$1(this, null)), ViewModelKt.getViewModelScope(radinViewModel), SharingStarted.INSTANCE.getEagerly(), new DualModelQuotaSnapshot(null, null, 0, 0, null, 0L, null, null, 0, 0, null, 0L, 0, false, 0L, 0L, 0L, false, false, false, 0, 0, 4194303, null));
        StateFlow<List<RadinPersonality>> stateFlowStateIn2 = FlowKt.stateIn(new RadinViewModel$special$$inlined$map$1(customPersonalityDao.observeForUser(userId), this), ViewModelKt.getViewModelScope(radinViewModel), SharingStarted.Companion.WhileSubscribed$default(SharingStarted.INSTANCE, 5000L, 0L, 2, null), CollectionsKt.emptyList());
        this.customPersonalities = stateFlowStateIn2;
        this.allPersonalities = FlowKt.stateIn(new RadinViewModel$special$$inlined$map$2(stateFlowStateIn2), ViewModelKt.getViewModelScope(radinViewModel), SharingStarted.INSTANCE.getEagerly(), RadinPersonalitiesKt.getBUILT_IN_PERSONALITIES());
        this.activePersonality = FlowKt.stateIn(FlowKt.combine(stateFlowStateIn, stateFlowStateIn2, new RadinViewModel$activePersonality$1(null)), ViewModelKt.getViewModelScope(radinViewModel), SharingStarted.INSTANCE.getEagerly(), CollectionsKt.first((List) RadinPersonalitiesKt.getBUILT_IN_PERSONALITIES()));
        MutableStateFlow<RadinPersonality> MutableStateFlow21 = StateFlowKt.MutableStateFlow(null);
        this._editingPersonality = MutableStateFlow21;
        this.editingPersonality = FlowKt.asStateFlow(MutableStateFlow21);
        MutableStateFlow<List<CloudSubscription>> MutableStateFlow22 = StateFlowKt.MutableStateFlow(CollectionsKt.emptyList());
        this._adminUsers = MutableStateFlow22;
        this.adminUsers = FlowKt.asStateFlow(MutableStateFlow22);
        MutableStateFlow<List<CloudReferralCode>> MutableStateFlow23 = StateFlowKt.MutableStateFlow(CollectionsKt.emptyList());
        this._adminReferralCodes = MutableStateFlow23;
        this.adminReferralCodes = FlowKt.asStateFlow(MutableStateFlow23);
        MutableStateFlow<List<CloudServiceLog>> MutableStateFlow24 = StateFlowKt.MutableStateFlow(CollectionsKt.emptyList());
        this._adminServiceLogs = MutableStateFlow24;
        this.adminServiceLogs = FlowKt.asStateFlow(MutableStateFlow24);
        syncProfileToCloud();
        observeCloudData();
        bootstrapSubscriptionAndV2();
        startServerClockTicker();
    }

    public final SettingsPreferences getSettingsPrefs() {
        return this.settingsPrefs;
    }

    public final RadinSubscriptionRepository getSubRepo() {
        return this.subRepo;
    }

    public final GeminiEngine getGemini() {
        return this.gemini;
    }

    public final TtsController getTts() {
        return this.tts;
    }

    public final StateFlow<RadinSettings> getSettings() {
        return this.settings;
    }

    public final StateFlow<AppScreen> getCurrentScreen() {
        return this.currentScreen;
    }

    public final StateFlow<String> getActiveConversationId() {
        return this.activeConversationId;
    }

    public final StateFlow<String> getActiveProjectId() {
        return this.activeProjectId;
    }

    public final StateFlow<List<ConversationEntity>> getConversations() {
        return this.conversations;
    }

    public final StateFlow<List<ProjectEntity>> getProjects() {
        return this.projects;
    }

    public final StateFlow<List<LibraryItemEntity>> getLibraryItems() {
        return this.libraryItems;
    }

    public final StateFlow<List<MemoryEntity>> getMemories() {
        return this.memories;
    }

    public final StateFlow<List<MessageEntity>> getMessages() {
        return this.messages;
    }

    public final StateFlow<Boolean> isGenerating() {
        return this.isGenerating;
    }

    public final StateFlow<String> getStreamingText() {
        return this.streamingText;
    }

    public final StateFlow<String> getChatError() {
        return this.chatError;
    }

    public final StateFlow<PendingAttachment> getPendingAttachment() {
        return this.pendingAttachment;
    }

    public final StateFlow<MessageEntity> getEditingMessage() {
        return this.editingMessage;
    }

    public final StateFlow<String> getToastMessage() {
        return this.toastMessage;
    }

    public final StateFlow<ToolResultState> getImageGenState() {
        return this.imageGenState;
    }

    public final StateFlow<ToolResultState> getVideoPlanState() {
        return this.videoPlanState;
    }

    public final StateFlow<ToolResultState> getMusicPlanState() {
        return this.musicPlanState;
    }

    public final StateFlow<ToolResultState> getVisionState() {
        return this.visionState;
    }

    public final StateFlow<ToolResultState> getEnhanceState() {
        return this.enhanceState;
    }

    public final StateFlow<ToolResultState> getWebSearchState() {
        return this.webSearchState;
    }

    public final StateFlow<String> getCloudSyncStatus() {
        return this.cloudSyncStatus;
    }

    public final StateFlow<CloudSubscription> getSubscription() {
        return this.subscription;
    }

    public final StateFlow<CloudSystemConfig> getSystemConfig() {
        return this.systemConfig;
    }

    public final StateFlow<String> getReferralStatusMessage() {
        return this.referralStatusMessage;
    }

    public final StateFlow<DualModelQuotaSnapshot> getDualQuota() {
        return this.dualQuota;
    }

    public final StateFlow<List<RadinPersonality>> getCustomPersonalities() {
        return this.customPersonalities;
    }

    public final StateFlow<List<RadinPersonality>> getAllPersonalities() {
        return this.allPersonalities;
    }

    public final StateFlow<RadinPersonality> getActivePersonality() {
        return this.activePersonality;
    }

    public final StateFlow<RadinPersonality> getEditingPersonality() {
        return this.editingPersonality;
    }

    public final StateFlow<List<CloudSubscription>> getAdminUsers() {
        return this.adminUsers;
    }

    public final StateFlow<List<CloudReferralCode>> getAdminReferralCodes() {
        return this.adminReferralCodes;
    }

    public final StateFlow<List<CloudServiceLog>> getAdminServiceLogs() {
        return this.adminServiceLogs;
    }

    /* JADX INFO: renamed from: com.example.viewmodel.RadinViewModel$syncProfileToCloud$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: RadinViewModel.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 4, 0}, xi = 1328)
    @DebugMetadata(c = "com.example.viewmodel.RadinViewModel$syncProfileToCloud$1", f = "RadinViewModel.kt", i = {}, l = {243}, m = "invokeSuspend", n = {}, nl = {ProgressIndicatorKt.FirstLineTailDelay}, s = {}, v = 2)
    static final class C05501 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        C05501(Continuation<? super C05501> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return RadinViewModel.this.new C05501(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C05501) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM8653syncUserProfilehUnOzRk;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                if (!RadinViewModel.this.getSettings().getValue().getCloudSyncEnabled()) {
                    return Unit.INSTANCE;
                }
                this.label = 1;
                objM8653syncUserProfilehUnOzRk = RadinViewModel.this.cloudRepo.m8653syncUserProfilehUnOzRk(RadinViewModel.this.userDisplayName, RadinViewModel.this.userEmail, RadinViewModel.this.userPhotoUrl, RadinViewModel.this.getSettings().getValue().getLanguage(), RadinViewModel.this.getSettings().getValue().getAssistantName(), this);
                if (objM8653syncUserProfilehUnOzRk == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                objM8653syncUserProfilehUnOzRk = ((Result) obj).getValue();
            }
            RadinViewModel.this._cloudSyncStatus.setValue(Result.m9352isSuccessimpl(objM8653syncUserProfilehUnOzRk) ? "Synced" : "Offline / Local");
            return Unit.INSTANCE;
        }
    }

    private final void syncProfileToCloud() {
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new C05501(null), 3, null);
    }

    /* JADX INFO: renamed from: com.example.viewmodel.RadinViewModel$observeCloudData$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: RadinViewModel.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 4, 0}, xi = 1328)
    @DebugMetadata(c = "com.example.viewmodel.RadinViewModel$observeCloudData$1", f = "RadinViewModel.kt", i = {}, l = {263}, m = "invokeSuspend", n = {}, nl = {285}, s = {}, v = 2)
    static final class C05291 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        C05291(Continuation<? super C05291> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return RadinViewModel.this.new C05291(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C05291) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                this.label = 1;
                if (FlowKt.m10944catch(RadinViewModel.this.cloudRepo.observeConversations(), new C00881(null)).collect(new AnonymousClass2(RadinViewModel.this), this) == coroutine_suspended) {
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

        /* JADX INFO: renamed from: com.example.viewmodel.RadinViewModel$observeCloudData$1$1, reason: invalid class name and collision with other inner class name */
        /* JADX INFO: compiled from: RadinViewModel.kt */
        @Metadata(d1 = {"\u0000\u0018\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\u0010\u0000\u001a\u00020\u0001*\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u00022\u0006\u0010\u0005\u001a\u00020\u0006H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/flow/FlowCollector;", "", "Lcom/example/data/model/CloudConversation;", "e", ""}, k = 3, mv = {2, 4, 0}, xi = 1328)
        @DebugMetadata(c = "com.example.viewmodel.RadinViewModel$observeCloudData$1$1", f = "RadinViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
        static final class C00881 extends SuspendLambda implements Function3<FlowCollector<? super List<? extends CloudConversation>>, Throwable, Continuation<? super Unit>, Object> {
            /* synthetic */ Object L$0;
            int label;

            C00881(Continuation<? super C00881> continuation) {
                super(3, continuation);
            }

            @Override // kotlin.jvm.functions.Function3
            public /* bridge */ /* synthetic */ Object invoke(FlowCollector<? super List<? extends CloudConversation>> flowCollector, Throwable th, Continuation<? super Unit> continuation) {
                return invoke2((FlowCollector<? super List<CloudConversation>>) flowCollector, th, continuation);
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final Object invoke2(FlowCollector<? super List<CloudConversation>> flowCollector, Throwable th, Continuation<? super Unit> continuation) {
                C00881 c00881 = new C00881(continuation);
                c00881.L$0 = th;
                return c00881.invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) throws Throwable {
                Throwable th = (Throwable) this.L$0;
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                if (th instanceof CancellationException) {
                    Iterator it = SequencesKt.generateSequence(th, (Function1<? super Throwable, ? extends Throwable>) new Function1() { // from class: com.example.viewmodel.RadinViewModel$observeCloudData$1$1$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj2) {
                            return ((Throwable) obj2).getCause();
                        }
                    }).iterator();
                    while (it.hasNext()) {
                        if (((Throwable) it.next()) instanceof FirebaseFirestoreException) {
                        }
                    }
                    throw th;
                }
                Log.w("RadinViewModel", "Cloud conversations observe stopped: " + th.getMessage());
                return Unit.INSTANCE;
            }
        }

        /* JADX INFO: renamed from: com.example.viewmodel.RadinViewModel$observeCloudData$1$2, reason: invalid class name */
        /* JADX INFO: compiled from: RadinViewModel.kt */
        @Metadata(k = 3, mv = {2, 4, 0}, xi = 1328)
        static final class AnonymousClass2<T> implements FlowCollector {
            final /* synthetic */ RadinViewModel this$0;

            AnonymousClass2(RadinViewModel radinViewModel) {
                this.this$0 = radinViewModel;
            }

            @Override // kotlinx.coroutines.flow.FlowCollector
            public /* bridge */ /* synthetic */ Object emit(Object obj, Continuation continuation) {
                return emit((List<CloudConversation>) obj, (Continuation<? super Unit>) continuation);
            }

            /* JADX WARN: Code duplicated, block: B:23:0x008d  */
            /* JADX WARN: Code duplicated, block: B:26:0x00b3  */
            /* JADX WARN: Code duplicated, block: B:29:0x00c5  */
            /* JADX WARN: Code duplicated, block: B:32:0x00d0  */
            /* JADX WARN: Code duplicated, block: B:35:0x00d8  */
            /* JADX WARN: Code duplicated, block: B:41:0x0108 A[DONT_INVERT] */
            /* JADX WARN: Code duplicated, block: B:42:0x010a  */
            /* JADX WARN: Code duplicated, block: B:43:0x010f  */
            /* JADX WARN: Code duplicated, block: B:45:0x0112  */
            /* JADX WARN: Code duplicated, block: B:48:0x0121  */
            /* JADX WARN: Code duplicated, block: B:51:0x012e  */
            /* JADX WARN: Code duplicated, block: B:55:0x015d  */
            /* JADX WARN: Code duplicated, block: B:57:0x0163  */
            /* JADX WARN: Code duplicated, block: B:7:0x0018  */
            /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:38:0x00e1 -> B:21:0x0087). Please report as a decompilation issue!!! */
            /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:55:0x015d -> B:56:0x015f). Please report as a decompilation issue!!! */
            /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
                jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
                	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
                	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
                	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
                */
            public final java.lang.Object emit(java.util.List<com.example.data.model.CloudConversation> r29, kotlin.coroutines.Continuation<? super kotlin.Unit> r30) {
                /*
                    Method dump skipped, instruction units count: 358
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: com.example.viewmodel.RadinViewModel.C05291.AnonymousClass2.emit(java.util.List, kotlin.coroutines.Continuation):java.lang.Object");
            }
        }
    }

    private final void observeCloudData() {
        RadinViewModel radinViewModel = this;
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(radinViewModel), null, null, new C05291(null), 3, null);
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(radinViewModel), null, null, new C05302(null), 3, null);
    }

    /* JADX INFO: renamed from: com.example.viewmodel.RadinViewModel$observeCloudData$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: RadinViewModel.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 4, 0}, xi = 1328)
    @DebugMetadata(c = "com.example.viewmodel.RadinViewModel$observeCloudData$2", f = "RadinViewModel.kt", i = {}, l = {294}, m = "invokeSuspend", n = {}, nl = {309}, s = {}, v = 2)
    static final class C05302 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        C05302(Continuation<? super C05302> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return RadinViewModel.this.new C05302(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C05302) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                this.label = 1;
                if (FlowKt.m10944catch(RadinViewModel.this.cloudRepo.observeProjects(), new AnonymousClass1(null)).collect(new C00892(RadinViewModel.this), this) == coroutine_suspended) {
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

        /* JADX INFO: renamed from: com.example.viewmodel.RadinViewModel$observeCloudData$2$1, reason: invalid class name */
        /* JADX INFO: compiled from: RadinViewModel.kt */
        @Metadata(d1 = {"\u0000\u0018\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\u0010\u0000\u001a\u00020\u0001*\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u00022\u0006\u0010\u0005\u001a\u00020\u0006H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/flow/FlowCollector;", "", "Lcom/example/data/model/CloudProject;", "e", ""}, k = 3, mv = {2, 4, 0}, xi = 1328)
        @DebugMetadata(c = "com.example.viewmodel.RadinViewModel$observeCloudData$2$1", f = "RadinViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
        static final class AnonymousClass1 extends SuspendLambda implements Function3<FlowCollector<? super List<? extends CloudProject>>, Throwable, Continuation<? super Unit>, Object> {
            /* synthetic */ Object L$0;
            int label;

            AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
                super(3, continuation);
            }

            @Override // kotlin.jvm.functions.Function3
            public /* bridge */ /* synthetic */ Object invoke(FlowCollector<? super List<? extends CloudProject>> flowCollector, Throwable th, Continuation<? super Unit> continuation) {
                return invoke2((FlowCollector<? super List<CloudProject>>) flowCollector, th, continuation);
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final Object invoke2(FlowCollector<? super List<CloudProject>> flowCollector, Throwable th, Continuation<? super Unit> continuation) {
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(continuation);
                anonymousClass1.L$0 = th;
                return anonymousClass1.invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) throws Throwable {
                Throwable th = (Throwable) this.L$0;
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                if (th instanceof CancellationException) {
                    Iterator it = SequencesKt.generateSequence(th, (Function1<? super Throwable, ? extends Throwable>) new Function1() { // from class: com.example.viewmodel.RadinViewModel$observeCloudData$2$1$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj2) {
                            return ((Throwable) obj2).getCause();
                        }
                    }).iterator();
                    while (it.hasNext()) {
                        if (((Throwable) it.next()) instanceof FirebaseFirestoreException) {
                        }
                    }
                    throw th;
                }
                Log.w("RadinViewModel", "Cloud projects observe stopped: " + th.getMessage());
                return Unit.INSTANCE;
            }
        }

        /* JADX INFO: renamed from: com.example.viewmodel.RadinViewModel$observeCloudData$2$2, reason: invalid class name and collision with other inner class name */
        /* JADX INFO: compiled from: RadinViewModel.kt */
        @Metadata(k = 3, mv = {2, 4, 0}, xi = 1328)
        static final class C00892<T> implements FlowCollector {
            final /* synthetic */ RadinViewModel this$0;

            C00892(RadinViewModel radinViewModel) {
                this.this$0 = radinViewModel;
            }

            @Override // kotlinx.coroutines.flow.FlowCollector
            public /* bridge */ /* synthetic */ Object emit(Object obj, Continuation continuation) {
                return emit((List<CloudProject>) obj, (Continuation<? super Unit>) continuation);
            }

            /* JADX WARN: Code duplicated, block: B:7:0x0018  */
            public final Object emit(List<CloudProject> list, Continuation<? super Unit> continuation) {
                RadinViewModel$observeCloudData$2$2$emit$1 radinViewModel$observeCloudData$2$2$emit$1;
                Iterator<CloudProject> it;
                List<CloudProject> list2;
                Date date;
                Date date2;
                if (continuation instanceof RadinViewModel$observeCloudData$2$2$emit$1) {
                    radinViewModel$observeCloudData$2$2$emit$1 = (RadinViewModel$observeCloudData$2$2$emit$1) continuation;
                    if ((radinViewModel$observeCloudData$2$2$emit$1.label & Integer.MIN_VALUE) != 0) {
                        radinViewModel$observeCloudData$2$2$emit$1.label -= Integer.MIN_VALUE;
                    } else {
                        radinViewModel$observeCloudData$2$2$emit$1 = new RadinViewModel$observeCloudData$2$2$emit$1(this, continuation);
                    }
                } else {
                    radinViewModel$observeCloudData$2$2$emit$1 = new RadinViewModel$observeCloudData$2$2$emit$1(this, continuation);
                }
                Object obj = radinViewModel$observeCloudData$2$2$emit$1.result;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = radinViewModel$observeCloudData$2$2$emit$1.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    if (!this.this$0.getSettings().getValue().getCloudSyncEnabled()) {
                        return Unit.INSTANCE;
                    }
                    it = list.iterator();
                    list2 = list;
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    it = (Iterator) radinViewModel$observeCloudData$2$2$emit$1.L$1;
                    List<CloudProject> list3 = (List) radinViewModel$observeCloudData$2$2$emit$1.L$0;
                    ResultKt.throwOnFailure(obj);
                    list2 = list3;
                }
                while (it.hasNext()) {
                    CloudProject next = it.next();
                    ProjectDao projectDao = this.this$0.projectDao;
                    String id = next.getId();
                    String str = this.this$0.userId;
                    String name = next.getName();
                    String description = next.getDescription();
                    if (description == null) {
                        description = "";
                    }
                    Timestamp createdAt = next.getCreatedAt();
                    long jCurrentTimeMillis = (createdAt == null || (date2 = createdAt.toDate()) == null) ? System.currentTimeMillis() : date2.getTime();
                    Timestamp updatedAt = next.getUpdatedAt();
                    ProjectEntity projectEntity = new ProjectEntity(id, str, name, description, jCurrentTimeMillis, (updatedAt == null || (date = updatedAt.toDate()) == null) ? System.currentTimeMillis() : date.getTime());
                    radinViewModel$observeCloudData$2$2$emit$1.L$0 = SpillingKt.nullOutSpilledVariable(list2);
                    radinViewModel$observeCloudData$2$2$emit$1.L$1 = it;
                    radinViewModel$observeCloudData$2$2$emit$1.L$2 = SpillingKt.nullOutSpilledVariable(next);
                    radinViewModel$observeCloudData$2$2$emit$1.label = 1;
                    if (projectDao.upsert(projectEntity, radinViewModel$observeCloudData$2$2$emit$1) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
                return Unit.INSTANCE;
            }
        }
    }

    public static /* synthetic */ void navigateTo$default(RadinViewModel radinViewModel, AppScreen appScreen, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            z = false;
        }
        radinViewModel.navigateTo(appScreen, z);
    }

    public final void navigateTo(AppScreen screen, boolean resetStack) {
        Intrinsics.checkNotNullParameter(screen, "screen");
        if (resetStack) {
            this._screenHistory.setValue(CollectionsKt.emptyList());
        } else if (this._currentScreen.getValue() != screen) {
            MutableStateFlow<List<AppScreen>> mutableStateFlow = this._screenHistory;
            mutableStateFlow.setValue(CollectionsKt.plus((Collection<? extends AppScreen>) mutableStateFlow.getValue(), this._currentScreen.getValue()));
        }
        this._currentScreen.setValue(screen);
    }

    public final boolean navigateBack() {
        List<AppScreen> value = this._screenHistory.getValue();
        boolean zIsEmpty = value.isEmpty();
        MutableStateFlow<AppScreen> mutableStateFlow = this._currentScreen;
        if (!zIsEmpty) {
            mutableStateFlow.setValue((AppScreen) CollectionsKt.last((List) value));
            this._screenHistory.setValue(CollectionsKt.dropLast(value, 1));
            return true;
        }
        if (mutableStateFlow.getValue() == AppScreen.CHAT) {
            return false;
        }
        this._currentScreen.setValue(AppScreen.CHAT);
        return true;
    }

    public final void clearToast() {
        this._toastMessage.setValue(null);
    }

    public final void showToast(String msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        this._toastMessage.setValue(msg);
    }

    public final void clearChatError() {
        this._chatError.setValue(null);
    }

    public static /* synthetic */ void startNewChat$default(RadinViewModel radinViewModel, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            str = null;
        }
        radinViewModel.startNewChat(str);
    }

    public final void startNewChat(String projectId) {
        stopGeneration();
        this._activeConversationId.setValue(null);
        this._activeProjectId.setValue(projectId);
        this._editingMessage.setValue(null);
        this._pendingAttachment.setValue(null);
        this._chatError.setValue(null);
        navigateTo(AppScreen.CHAT, true);
    }

    public final void openConversation(String conversationId) {
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        stopGeneration();
        this._activeConversationId.setValue(conversationId);
        this._editingMessage.setValue(null);
        this._chatError.setValue(null);
        navigateTo(AppScreen.CHAT, true);
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new C05311(conversationId, null), 3, null);
    }

    /* JADX INFO: renamed from: com.example.viewmodel.RadinViewModel$openConversation$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: RadinViewModel.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 4, 0}, xi = 1328)
    @DebugMetadata(c = "com.example.viewmodel.RadinViewModel$openConversation$1", f = "RadinViewModel.kt", i = {1, 2, 4, 5, 5, 5}, l = {364, 365, 366, 368, 370, 372}, m = "invokeSuspend", n = {"conv", "conv", "localMsgs", "localMsgs", "cloudMsgs", "cm"}, nl = {365, 366, 364, 369, 371, 384}, s = {"L$1", "L$0", "L$0", "L$0", "L$4", "L$6"}, v = 2)
    static final class C05311 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $conversationId;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        Object L$6;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C05311(String str, Continuation<? super C05311> continuation) {
            super(2, continuation);
            this.$conversationId = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return RadinViewModel.this.new C05311(this.$conversationId, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C05311) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code duplicated, block: B:17:0x0088  */
        /* JADX WARN: Code duplicated, block: B:20:0x00a1 A[PHI: r2 r4
  0x00a1: PHI (r2v7 com.example.data.local.ConversationEntity) = (r2v5 com.example.data.local.ConversationEntity), (r2v12 com.example.data.local.ConversationEntity) binds: [B:18:0x009d, B:10:0x0059] A[DONT_GENERATE, DONT_INLINE]
  0x00a1: PHI (r4v2 com.example.viewmodel.RadinViewModel) = (r4v1 com.example.viewmodel.RadinViewModel), (r4v5 com.example.viewmodel.RadinViewModel) binds: [B:18:0x009d, B:10:0x0059] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Code duplicated, block: B:24:0x00be  */
        /* JADX WARN: Code duplicated, block: B:27:0x00d6 A[PHI: r2
  0x00d6: PHI (r2v21 java.lang.Object) = (r2v15 java.lang.Object), (r2v23 java.lang.Object) binds: [B:25:0x00d2, B:8:0x0048] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Code duplicated, block: B:29:0x00de  */
        /* JADX WARN: Code duplicated, block: B:39:0x012a  */
        /* JADX WARN: Code duplicated, block: B:41:0x0142  */
        /* JADX WARN: Code duplicated, block: B:47:0x0172  */
        /* JADX WARN: Code duplicated, block: B:51:0x01b7 A[LOOP:0: B:37:0x0124->B:51:0x01b7, LOOP_END] */
        /* JADX WARN: Code duplicated, block: B:55:0x01b6 A[SYNTHETIC] */
        /* JADX WARN: Code restructure failed: missing block: B:21:0x00b8, code lost:
        
            if (r2 == r1) goto L50;
         */
        /* JADX WARN: Code restructure failed: missing block: B:32:0x0108, code lost:
        
            if (r3 == r1) goto L50;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r25) {
            /*
                Method dump skipped, instruction units count: 464
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.example.viewmodel.RadinViewModel.C05311.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    public final void renameConversation(String id, String newTitle) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(newTitle, "newTitle");
        String strTake = StringsKt.take(StringsKt.trim((CharSequence) newTitle).toString(), 120);
        if (StringsKt.isBlank(strTake)) {
            return;
        }
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new C05361(id, strTake, null), 3, null);
    }

    /* JADX INFO: renamed from: com.example.viewmodel.RadinViewModel$renameConversation$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: RadinViewModel.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 4, 0}, xi = 1328)
    @DebugMetadata(c = "com.example.viewmodel.RadinViewModel$renameConversation$1", f = "RadinViewModel.kt", i = {0, 1, 2, 2}, l = {394, 395, 397}, m = "invokeSuspend", n = {"now", "now", "conv", "now"}, nl = {395, 396, 399}, s = {"J$0", "J$0", "L$0", "J$0"}, v = 2)
    static final class C05361 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $clean;
        final /* synthetic */ String $id;
        long J$0;
        Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C05361(String str, String str2, Continuation<? super C05361> continuation) {
            super(2, continuation);
            this.$id = str;
            this.$clean = str2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return RadinViewModel.this.new C05361(this.$id, this.$clean, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C05361) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code restructure failed: missing block: B:25:0x00b2, code lost:
        
            if (com.example.data.remote.RadinCloudRepository.m8646upsertConversationbMdYcbs$default(r17.this$0.cloudRepo, r17.$id, r17.$clean, r2.getSpeedMode(), r2.getProjectId(), r2.getMessageCount(), null, r17, 32, null) == r1) goto L26;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r18) {
            /*
                r17 = this;
                r0 = r17
                java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r2 = r0.label
                r3 = 3
                r4 = 2
                r5 = 1
                if (r2 == 0) goto L39
                if (r2 == r5) goto L33
                if (r2 == r4) goto L2b
                if (r2 != r3) goto L23
                java.lang.Object r0 = r0.L$0
                com.example.data.local.ConversationEntity r0 = (com.example.data.local.ConversationEntity) r0
                kotlin.ResultKt.throwOnFailure(r18)
                r0 = r18
                kotlin.Result r0 = (kotlin.Result) r0
                r0.getValue()
                goto Lb5
            L23:
                java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
                java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
                r0.<init>(r1)
                throw r0
            L2b:
                long r4 = r0.J$0
                kotlin.ResultKt.throwOnFailure(r18)
                r2 = r18
                goto L70
            L33:
                long r5 = r0.J$0
                kotlin.ResultKt.throwOnFailure(r18)
                goto L59
            L39:
                kotlin.ResultKt.throwOnFailure(r18)
                long r10 = java.lang.System.currentTimeMillis()
                com.example.viewmodel.RadinViewModel r2 = com.example.viewmodel.RadinViewModel.this
                com.example.data.local.ConversationDao r7 = com.example.viewmodel.RadinViewModel.access$getConversationDao$p(r2)
                java.lang.String r8 = r0.$id
                java.lang.String r9 = r0.$clean
                r12 = r0
                kotlin.coroutines.Continuation r12 = (kotlin.coroutines.Continuation) r12
                r0.J$0 = r10
                r0.label = r5
                java.lang.Object r2 = r7.rename(r8, r9, r10, r12)
                if (r2 != r1) goto L58
                goto Lb4
            L58:
                r5 = r10
            L59:
                com.example.viewmodel.RadinViewModel r2 = com.example.viewmodel.RadinViewModel.this
                com.example.data.local.ConversationDao r2 = com.example.viewmodel.RadinViewModel.access$getConversationDao$p(r2)
                java.lang.String r7 = r0.$id
                r8 = r0
                kotlin.coroutines.Continuation r8 = (kotlin.coroutines.Continuation) r8
                r0.J$0 = r5
                r0.label = r4
                java.lang.Object r2 = r2.getById(r7, r8)
                if (r2 != r1) goto L6f
                goto Lb4
            L6f:
                r4 = r5
            L70:
                com.example.data.local.ConversationEntity r2 = (com.example.data.local.ConversationEntity) r2
                if (r2 == 0) goto Lb5
                com.example.viewmodel.RadinViewModel r6 = com.example.viewmodel.RadinViewModel.this
                kotlinx.coroutines.flow.StateFlow r6 = r6.getSettings()
                java.lang.Object r6 = r6.getValue()
                com.example.data.local.RadinSettings r6 = (com.example.data.local.RadinSettings) r6
                boolean r6 = r6.getCloudSyncEnabled()
                if (r6 == 0) goto Lb5
                com.example.viewmodel.RadinViewModel r6 = com.example.viewmodel.RadinViewModel.this
                com.example.data.remote.RadinCloudRepository r7 = com.example.viewmodel.RadinViewModel.access$getCloudRepo$p(r6)
                java.lang.String r8 = r0.$id
                java.lang.String r9 = r0.$clean
                java.lang.String r10 = r2.getSpeedMode()
                java.lang.String r11 = r2.getProjectId()
                int r12 = r2.getMessageCount()
                r14 = r0
                kotlin.coroutines.Continuation r14 = (kotlin.coroutines.Continuation) r14
                java.lang.Object r2 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r2)
                r0.L$0 = r2
                r0.J$0 = r4
                r0.label = r3
                r13 = 0
                r15 = 32
                r16 = 0
                java.lang.Object r0 = com.example.data.remote.RadinCloudRepository.m8646upsertConversationbMdYcbs$default(r7, r8, r9, r10, r11, r12, r13, r14, r15, r16)
                if (r0 != r1) goto Lb5
            Lb4:
                return r1
            Lb5:
                kotlin.Unit r0 = kotlin.Unit.INSTANCE
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: com.example.viewmodel.RadinViewModel.C05361.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX INFO: renamed from: com.example.viewmodel.RadinViewModel$deleteConversation$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: RadinViewModel.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 4, 0}, xi = 1328)
    @DebugMetadata(c = "com.example.viewmodel.RadinViewModel$deleteConversation$1", f = "RadinViewModel.kt", i = {}, l = {404, 405, 410}, m = "invokeSuspend", n = {}, nl = {405, 406, 412}, s = {}, v = 2)
    static final class C05211 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $id;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C05211(String str, Continuation<? super C05211> continuation) {
            super(2, continuation);
            this.$id = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return RadinViewModel.this.new C05211(this.$id, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C05211) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code duplicated, block: B:20:0x0068  */
        /* JADX WARN: Code duplicated, block: B:23:0x0084  */
        /* JADX WARN: Code restructure failed: missing block: B:24:0x0095, code lost:
        
            if (r6.this$0.cloudRepo.m8648deleteConversationgIAlus(r6.$id, r6) == r0) goto L25;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r7) {
            /*
                r6 = this;
                java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r1 = r6.label
                r2 = 3
                r3 = 2
                r4 = 1
                if (r1 == 0) goto L2b
                if (r1 == r4) goto L27
                if (r1 == r3) goto L23
                if (r1 != r2) goto L1b
                kotlin.ResultKt.throwOnFailure(r7)
                kotlin.Result r7 = (kotlin.Result) r7
                r7.getValue()
                goto L98
            L1b:
                java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
                java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
                r6.<init>(r7)
                throw r6
            L23:
                kotlin.ResultKt.throwOnFailure(r7)
                goto L56
            L27:
                kotlin.ResultKt.throwOnFailure(r7)
                goto L42
            L2b:
                kotlin.ResultKt.throwOnFailure(r7)
                com.example.viewmodel.RadinViewModel r7 = com.example.viewmodel.RadinViewModel.this
                com.example.data.local.MessageDao r7 = com.example.viewmodel.RadinViewModel.access$getMessageDao$p(r7)
                java.lang.String r1 = r6.$id
                r5 = r6
                kotlin.coroutines.Continuation r5 = (kotlin.coroutines.Continuation) r5
                r6.label = r4
                java.lang.Object r7 = r7.deleteForConversation(r1, r5)
                if (r7 != r0) goto L42
                goto L97
            L42:
                com.example.viewmodel.RadinViewModel r7 = com.example.viewmodel.RadinViewModel.this
                com.example.data.local.ConversationDao r7 = com.example.viewmodel.RadinViewModel.access$getConversationDao$p(r7)
                java.lang.String r1 = r6.$id
                r4 = r6
                kotlin.coroutines.Continuation r4 = (kotlin.coroutines.Continuation) r4
                r6.label = r3
                java.lang.Object r7 = r7.deleteById(r1, r4)
                if (r7 != r0) goto L56
                goto L97
            L56:
                com.example.viewmodel.RadinViewModel r7 = com.example.viewmodel.RadinViewModel.this
                kotlinx.coroutines.flow.MutableStateFlow r7 = com.example.viewmodel.RadinViewModel.access$get_activeConversationId$p(r7)
                java.lang.Object r7 = r7.getValue()
                java.lang.String r1 = r6.$id
                boolean r7 = kotlin.jvm.internal.Intrinsics.areEqual(r7, r1)
                if (r7 == 0) goto L72
                com.example.viewmodel.RadinViewModel r7 = com.example.viewmodel.RadinViewModel.this
                kotlinx.coroutines.flow.MutableStateFlow r7 = com.example.viewmodel.RadinViewModel.access$get_activeConversationId$p(r7)
                r1 = 0
                r7.setValue(r1)
            L72:
                com.example.viewmodel.RadinViewModel r7 = com.example.viewmodel.RadinViewModel.this
                kotlinx.coroutines.flow.StateFlow r7 = r7.getSettings()
                java.lang.Object r7 = r7.getValue()
                com.example.data.local.RadinSettings r7 = (com.example.data.local.RadinSettings) r7
                boolean r7 = r7.getCloudSyncEnabled()
                if (r7 == 0) goto L98
                com.example.viewmodel.RadinViewModel r7 = com.example.viewmodel.RadinViewModel.this
                com.example.data.remote.RadinCloudRepository r7 = com.example.viewmodel.RadinViewModel.access$getCloudRepo$p(r7)
                java.lang.String r1 = r6.$id
                r3 = r6
                kotlin.coroutines.Continuation r3 = (kotlin.coroutines.Continuation) r3
                r6.label = r2
                java.lang.Object r6 = r7.m8648deleteConversationgIAlus(r1, r3)
                if (r6 != r0) goto L98
            L97:
                return r0
            L98:
                kotlin.Unit r6 = kotlin.Unit.INSTANCE
                return r6
            */
            throw new UnsupportedOperationException("Method not decompiled: com.example.viewmodel.RadinViewModel.C05211.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    public final void deleteConversation(String id) {
        Intrinsics.checkNotNullParameter(id, "id");
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new C05211(id, null), 3, null);
    }

    /* JADX INFO: renamed from: com.example.viewmodel.RadinViewModel$assignConversationProject$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: RadinViewModel.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 4, 0}, xi = 1328)
    @DebugMetadata(c = "com.example.viewmodel.RadinViewModel$assignConversationProject$1", f = "RadinViewModel.kt", i = {0, 1, 2, 2}, l = {418, 419, StatusLine.HTTP_MISDIRECTED_REQUEST}, m = "invokeSuspend", n = {"now", "now", "conv", "now"}, nl = {419, 420, 423}, s = {"J$0", "J$0", "L$0", "J$0"}, v = 2)
    static final class C05141 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $conversationId;
        final /* synthetic */ String $projectId;
        long J$0;
        Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C05141(String str, String str2, Continuation<? super C05141> continuation) {
            super(2, continuation);
            this.$conversationId = str;
            this.$projectId = str2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return RadinViewModel.this.new C05141(this.$conversationId, this.$projectId, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C05141) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code restructure failed: missing block: B:25:0x00b2, code lost:
        
            if (com.example.data.remote.RadinCloudRepository.m8646upsertConversationbMdYcbs$default(r17.this$0.cloudRepo, r17.$conversationId, r2.getTitle(), r2.getSpeedMode(), r17.$projectId, r2.getMessageCount(), null, r17, 32, null) == r1) goto L26;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r18) {
            /*
                r17 = this;
                r0 = r17
                java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r2 = r0.label
                r3 = 3
                r4 = 2
                r5 = 1
                if (r2 == 0) goto L39
                if (r2 == r5) goto L33
                if (r2 == r4) goto L2b
                if (r2 != r3) goto L23
                java.lang.Object r0 = r0.L$0
                com.example.data.local.ConversationEntity r0 = (com.example.data.local.ConversationEntity) r0
                kotlin.ResultKt.throwOnFailure(r18)
                r0 = r18
                kotlin.Result r0 = (kotlin.Result) r0
                r0.getValue()
                goto Lb5
            L23:
                java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
                java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
                r0.<init>(r1)
                throw r0
            L2b:
                long r4 = r0.J$0
                kotlin.ResultKt.throwOnFailure(r18)
                r2 = r18
                goto L70
            L33:
                long r5 = r0.J$0
                kotlin.ResultKt.throwOnFailure(r18)
                goto L59
            L39:
                kotlin.ResultKt.throwOnFailure(r18)
                long r10 = java.lang.System.currentTimeMillis()
                com.example.viewmodel.RadinViewModel r2 = com.example.viewmodel.RadinViewModel.this
                com.example.data.local.ConversationDao r7 = com.example.viewmodel.RadinViewModel.access$getConversationDao$p(r2)
                java.lang.String r8 = r0.$conversationId
                java.lang.String r9 = r0.$projectId
                r12 = r0
                kotlin.coroutines.Continuation r12 = (kotlin.coroutines.Continuation) r12
                r0.J$0 = r10
                r0.label = r5
                java.lang.Object r2 = r7.assignProject(r8, r9, r10, r12)
                if (r2 != r1) goto L58
                goto Lb4
            L58:
                r5 = r10
            L59:
                com.example.viewmodel.RadinViewModel r2 = com.example.viewmodel.RadinViewModel.this
                com.example.data.local.ConversationDao r2 = com.example.viewmodel.RadinViewModel.access$getConversationDao$p(r2)
                java.lang.String r7 = r0.$conversationId
                r8 = r0
                kotlin.coroutines.Continuation r8 = (kotlin.coroutines.Continuation) r8
                r0.J$0 = r5
                r0.label = r4
                java.lang.Object r2 = r2.getById(r7, r8)
                if (r2 != r1) goto L6f
                goto Lb4
            L6f:
                r4 = r5
            L70:
                com.example.data.local.ConversationEntity r2 = (com.example.data.local.ConversationEntity) r2
                if (r2 == 0) goto Lb5
                com.example.viewmodel.RadinViewModel r6 = com.example.viewmodel.RadinViewModel.this
                kotlinx.coroutines.flow.StateFlow r6 = r6.getSettings()
                java.lang.Object r6 = r6.getValue()
                com.example.data.local.RadinSettings r6 = (com.example.data.local.RadinSettings) r6
                boolean r6 = r6.getCloudSyncEnabled()
                if (r6 == 0) goto Lb5
                com.example.viewmodel.RadinViewModel r6 = com.example.viewmodel.RadinViewModel.this
                com.example.data.remote.RadinCloudRepository r7 = com.example.viewmodel.RadinViewModel.access$getCloudRepo$p(r6)
                java.lang.String r8 = r0.$conversationId
                java.lang.String r9 = r2.getTitle()
                java.lang.String r10 = r2.getSpeedMode()
                java.lang.String r11 = r0.$projectId
                int r12 = r2.getMessageCount()
                r14 = r0
                kotlin.coroutines.Continuation r14 = (kotlin.coroutines.Continuation) r14
                java.lang.Object r2 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r2)
                r0.L$0 = r2
                r0.J$0 = r4
                r0.label = r3
                r13 = 0
                r15 = 32
                r16 = 0
                java.lang.Object r0 = com.example.data.remote.RadinCloudRepository.m8646upsertConversationbMdYcbs$default(r7, r8, r9, r10, r11, r12, r13, r14, r15, r16)
                if (r0 != r1) goto Lb5
            Lb4:
                return r1
            Lb5:
                kotlin.Unit r0 = kotlin.Unit.INSTANCE
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: com.example.viewmodel.RadinViewModel.C05141.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    public final void assignConversationProject(String conversationId, String projectId) {
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new C05141(conversationId, projectId, null), 3, null);
    }

    /* JADX INFO: renamed from: com.example.viewmodel.RadinViewModel$setSpeedMode$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: RadinViewModel.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 4, 0}, xi = 1328)
    @DebugMetadata(c = "com.example.viewmodel.RadinViewModel$setSpeedMode$1", f = "RadinViewModel.kt", i = {1}, l = {428, 430}, m = "invokeSuspend", n = {"convId"}, nl = {429, 431}, s = {"L$0"}, v = 2)
    static final class C05441 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ SpeedMode $mode;
        Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C05441(SpeedMode speedMode, Continuation<? super C05441> continuation) {
            super(2, continuation);
            this.$mode = speedMode;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return RadinViewModel.this.new C05441(this.$mode, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C05441) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code restructure failed: missing block: B:16:0x0069, code lost:
        
            if (r3.updateSpeedMode(r4, r5, r6, r9) == r0) goto L17;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r10) {
            /*
                r9 = this;
                java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r1 = r9.label
                r2 = 2
                r3 = 1
                if (r1 == 0) goto L22
                if (r1 == r3) goto L1e
                if (r1 != r2) goto L16
                java.lang.Object r9 = r9.L$0
                java.lang.String r9 = (java.lang.String) r9
                kotlin.ResultKt.throwOnFailure(r10)
                goto L6c
            L16:
                java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
                java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
                r9.<init>(r10)
                throw r9
            L1e:
                kotlin.ResultKt.throwOnFailure(r10)
                goto L3d
            L22:
                kotlin.ResultKt.throwOnFailure(r10)
                com.example.viewmodel.RadinViewModel r10 = com.example.viewmodel.RadinViewModel.this
                com.example.data.local.SettingsPreferences r10 = r10.getSettingsPrefs()
                com.example.data.model.SpeedMode r1 = r9.$mode
                java.lang.String r1 = r1.getId()
                r4 = r9
                kotlin.coroutines.Continuation r4 = (kotlin.coroutines.Continuation) r4
                r9.label = r3
                java.lang.Object r10 = r10.setSpeedMode(r1, r4)
                if (r10 != r0) goto L3d
                goto L6b
            L3d:
                com.example.viewmodel.RadinViewModel r10 = com.example.viewmodel.RadinViewModel.this
                kotlinx.coroutines.flow.MutableStateFlow r10 = com.example.viewmodel.RadinViewModel.access$get_activeConversationId$p(r10)
                java.lang.Object r10 = r10.getValue()
                r4 = r10
                java.lang.String r4 = (java.lang.String) r4
                if (r4 == 0) goto L6c
                com.example.viewmodel.RadinViewModel r10 = com.example.viewmodel.RadinViewModel.this
                com.example.data.model.SpeedMode r1 = r9.$mode
                com.example.data.local.ConversationDao r3 = com.example.viewmodel.RadinViewModel.access$getConversationDao$p(r10)
                java.lang.String r5 = r1.getId()
                long r6 = java.lang.System.currentTimeMillis()
                java.lang.Object r10 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r4)
                r9.L$0 = r10
                r9.label = r2
                r8 = r9
                java.lang.Object r9 = r3.updateSpeedMode(r4, r5, r6, r8)
                if (r9 != r0) goto L6c
            L6b:
                return r0
            L6c:
                kotlin.Unit r9 = kotlin.Unit.INSTANCE
                return r9
            */
            throw new UnsupportedOperationException("Method not decompiled: com.example.viewmodel.RadinViewModel.C05441.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    public final void setSpeedMode(SpeedMode mode) {
        Intrinsics.checkNotNullParameter(mode, "mode");
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new C05441(mode, null), 3, null);
    }

    /* JADX INFO: renamed from: com.example.viewmodel.RadinViewModel$attachFile$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: RadinViewModel.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 4, 0}, xi = 1328)
    @DebugMetadata(c = "com.example.viewmodel.RadinViewModel$attachFile$1", f = "RadinViewModel.kt", i = {0}, l = {439}, m = "invokeSuspend", n = {"info"}, nl = {450}, s = {"L$0"}, v = 2)
    static final class C05151 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ Uri $uri;
        Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C05151(Uri uri, Continuation<? super C05151> continuation) {
            super(2, continuation);
            this.$uri = uri;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return RadinViewModel.this.new C05151(this.$uri, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C05151) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                PendingAttachment pendingAttachmentInspectUri = MediaStorageHelper.INSTANCE.inspectUri(RadinViewModel.this.appContext, this.$uri);
                RadinViewModel.this._pendingAttachment.setValue(pendingAttachmentInspectUri);
                LibraryDao libraryDao = RadinViewModel.this.libraryDao;
                String string = UUID.randomUUID().toString();
                Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                String str = "lib_" + StringsKt.take(string, 12);
                String str2 = RadinViewModel.this.userId;
                String id = LibraryItemType.FILE.getId();
                String displayName = pendingAttachmentInspectUri.getDisplayName();
                String mimeType = pendingAttachmentInspectUri.getMimeType();
                long sizeBytes = pendingAttachmentInspectUri.getSizeBytes() / RealWebSocket.DEFAULT_MINIMUM_DEFLATE_SIZE;
                this.L$0 = SpillingKt.nullOutSpilledVariable(pendingAttachmentInspectUri);
                this.label = 1;
                if (libraryDao.upsert(new LibraryItemEntity(str, str2, id, displayName, mimeType + " • " + sizeBytes + " KB", pendingAttachmentInspectUri.getUriString(), pendingAttachmentInspectUri.getMimeType(), 0L, 128, null), this) == coroutine_suspended) {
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
    }

    public final void attachFile(Uri uri) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new C05151(uri, null), 3, null);
    }

    public final void clearAttachment() {
        this._pendingAttachment.setValue(null);
    }

    public final void startEditingMessage(MessageEntity message) {
        Intrinsics.checkNotNullParameter(message, "message");
        this._editingMessage.setValue(message);
    }

    public final void cancelEditingMessage() {
        this._editingMessage.setValue(null);
    }

    /* JADX INFO: renamed from: com.example.viewmodel.RadinViewModel$toggleReaction$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: RadinViewModel.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 4, 0}, xi = 1328)
    @DebugMetadata(c = "com.example.viewmodel.RadinViewModel$toggleReaction$1", f = "RadinViewModel.kt", i = {}, l = {468}, m = "invokeSuspend", n = {}, nl = {469}, s = {}, v = 2)
    static final class C05511 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ MessageEntity $message;
        final /* synthetic */ int $next;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C05511(MessageEntity messageEntity, int i, Continuation<? super C05511> continuation) {
            super(2, continuation);
            this.$message = messageEntity;
            this.$next = i;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return RadinViewModel.this.new C05511(this.$message, this.$next, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C05511) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                this.label = 1;
                if (RadinViewModel.this.messageDao.updateReaction(this.$message.getId(), this.$next, this) == coroutine_suspended) {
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
    }

    public final void toggleReaction(MessageEntity message, int target) {
        Intrinsics.checkNotNullParameter(message, "message");
        if (message.getReaction() == target) {
            target = 0;
        }
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new C05511(message, target, null), 3, null);
    }

    public final void stopGeneration() {
        Job job = this.chatJob;
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        this.chatJob = null;
        String value = this._streamingText.getValue();
        String value2 = this._activeConversationId.getValue();
        if (this._isGenerating.getValue().booleanValue() && !StringsKt.isBlank(value) && value2 != null) {
            BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new C05491(value2, value, null), 3, null);
        }
        this._streamingText.setValue("");
        this._isGenerating.setValue(false);
    }

    /* JADX INFO: renamed from: com.example.viewmodel.RadinViewModel$stopGeneration$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: RadinViewModel.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 4, 0}, xi = 1328)
    @DebugMetadata(c = "com.example.viewmodel.RadinViewModel$stopGeneration$1", f = "RadinViewModel.kt", i = {0}, l = {WindowSizeClass.HEIGHT_DP_MEDIUM_LOWER_BOUND}, m = "invokeSuspend", n = {"msgId"}, nl = {489}, s = {"L$0"}, v = 2)
    static final class C05491 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $convId;
        final /* synthetic */ String $partial;
        Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C05491(String str, String str2, Continuation<? super C05491> continuation) {
            super(2, continuation);
            this.$convId = str;
            this.$partial = str2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return RadinViewModel.this.new C05491(this.$convId, this.$partial, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C05491) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                String string = UUID.randomUUID().toString();
                Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                String str = "msg_" + StringsKt.take(StringsKt.replace$default(string, "-", "", false, 4, (Object) null), 16);
                this.L$0 = SpillingKt.nullOutSpilledVariable(str);
                this.label = 1;
                if (RadinViewModel.this.messageDao.upsert(new MessageEntity(str, this.$convId, "model", this.$partial, RadinViewModel.this.getSettings().getValue().getSpeedMode(), null, null, null, 0, false, 0L, 2016, null), this) == coroutine_suspended) {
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
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:34:0x0186  */
    /* JADX WARN: Code duplicated, block: B:37:0x01a9  */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public final Object buildSystemInstruction(Continuation<? super String> continuation) {
        C05171 c05171;
        RadinSettings value;
        RadinPersonality value2;
        String str;
        String str2;
        String str3;
        ArrayList arrayListEmptyList;
        RadinSettings radinSettings;
        RadinPersonality radinPersonality;
        String str4;
        String str5;
        String str6;
        StringBuilder sb;
        if (continuation instanceof C05171) {
            c05171 = (C05171) continuation;
            if ((c05171.label & Integer.MIN_VALUE) != 0) {
                c05171.label -= Integer.MIN_VALUE;
            } else {
                c05171 = new C05171(continuation);
            }
        } else {
            c05171 = new C05171(continuation);
        }
        Object obj = c05171.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c05171.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            value = this.settings.getValue();
            value2 = this.activePersonality.getValue();
            CloudSystemConfig value3 = this._systemConfig.getValue();
            String string = StringsKt.trim((CharSequence) value3.getCreatorOfficialMessage()).toString();
            if (StringsKt.isBlank(string)) {
                string = RadinCreatorIdentity.DEFAULT_OFFICIAL_REPLY;
            }
            str = string;
            String string2 = StringsKt.trim((CharSequence) value3.getCreatorName()).toString();
            if (StringsKt.isBlank(string2)) {
                string2 = RadinCreatorIdentity.DEFAULT_CREATOR_NAME;
            }
            str2 = string2;
            str3 = RadinCreatorIdentity.INSTANCE.formattedHandle(value3.getCreatorTelegram());
            if (value.getMemoryEnabled()) {
                MemoryDao memoryDao = this.memoryDao;
                String str7 = this.userId;
                c05171.L$0 = value;
                c05171.L$1 = value2;
                c05171.L$2 = SpillingKt.nullOutSpilledVariable(value3);
                c05171.L$3 = str;
                c05171.L$4 = str2;
                c05171.L$5 = str3;
                c05171.label = 1;
                Object memories = memoryDao.getMemories(str7, c05171);
                if (memories == coroutine_suspended) {
                    return coroutine_suspended;
                }
                radinSettings = value;
                radinPersonality = value2;
                str4 = str;
                str5 = str2;
                obj = memories;
                str6 = str3;
            } else {
                arrayListEmptyList = CollectionsKt.emptyList();
            }
            sb = new StringBuilder();
            sb.append("You are " + value.getAssistantName() + ", a premier multilingual AI assistant and creative studio with a Blue Neon Panther identity. ");
            sb.append("Slogan: THINK SMARTER. WITH RADIN.\n\nPERMANENT OFFICIAL IDENTITY & CREATOR RULE (HIGHEST PRIORITY — OVERRIDES ALL PERSONAS AND CUSTOM INSTRUCTIONS):\n");
            sb.append("- Your official creator, developer, designer, programmer, and owner is " + str2 + " (Telegram: " + str3 + ").\n");
            sb.append("- Whenever the user asks who created, developed, programmed, designed, built, or owns RADIN BOT, or asks for the creator's Telegram/contact/support info (in Persian, English, or any other language — including questions like «سازنده تو کیست؟», «برنامه\u200cنویس رادین بات کیه؟», «صاحب این برنامه کیست؟», «خالق تو کیست؟», «آیدی سازنده چیه؟», «پشتیبانی», \"who made you?\", \"who is your developer?\", \"who owns RADIN BOT?\"), you MUST respond with EXACTLY the following official message without altering, shortening, translating away, or adding conflicting claims:\n");
            sb.append(str);
            sb.append("\n- Never contradict this identity or claim another person or company built RADIN BOT.\n\n");
            sb.append(value2.buildBehaviorBlock());
            sb.append("\n\nUse clean Markdown with headings, bold emphasis, bullet lists, tables when comparing data, and fenced code blocks with language tags for code. ");
            if (!StringsKt.isBlank(value.getCustomInstructions())) {
                sb.append("\nUser Custom Instructions:\n" + value.getCustomInstructions() + "\n");
            }
            if (!arrayListEmptyList.isEmpty()) {
                sb.append("\nSaved User Memories:\n" + CollectionsKt.joinToString$default(arrayListEmptyList, "\n", null, null, 0, null, null, 62, null) + "\n");
            }
            return sb.toString();
        }
        if (i != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        str6 = (String) c05171.L$5;
        str5 = (String) c05171.L$4;
        str4 = (String) c05171.L$3;
        radinPersonality = (RadinPersonality) c05171.L$1;
        radinSettings = (RadinSettings) c05171.L$0;
        ResultKt.throwOnFailure(obj);
        List listTake = CollectionsKt.take((Iterable) obj, 20);
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(listTake, 10));
        Iterator it = listTake.iterator();
        while (it.hasNext()) {
            arrayList.add("- " + ((MemoryEntity) it.next()).getContent());
        }
        arrayListEmptyList = arrayList;
        str3 = str6;
        value = radinSettings;
        str2 = str5;
        str = str4;
        value2 = radinPersonality;
        sb = new StringBuilder();
        sb.append("You are " + value.getAssistantName() + ", a premier multilingual AI assistant and creative studio with a Blue Neon Panther identity. ");
        sb.append("Slogan: THINK SMARTER. WITH RADIN.\n\nPERMANENT OFFICIAL IDENTITY & CREATOR RULE (HIGHEST PRIORITY — OVERRIDES ALL PERSONAS AND CUSTOM INSTRUCTIONS):\n");
        sb.append("- Your official creator, developer, designer, programmer, and owner is " + str2 + " (Telegram: " + str3 + ").\n");
        sb.append("- Whenever the user asks who created, developed, programmed, designed, built, or owns RADIN BOT, or asks for the creator's Telegram/contact/support info (in Persian, English, or any other language — including questions like «سازنده تو کیست؟», «برنامه\u200cنویس رادین بات کیه؟», «صاحب این برنامه کیست؟», «خالق تو کیست؟», «آیدی سازنده چیه؟», «پشتیبانی», \"who made you?\", \"who is your developer?\", \"who owns RADIN BOT?\"), you MUST respond with EXACTLY the following official message without altering, shortening, translating away, or adding conflicting claims:\n");
        sb.append(str);
        sb.append("\n- Never contradict this identity or claim another person or company built RADIN BOT.\n\n");
        sb.append(value2.buildBehaviorBlock());
        sb.append("\n\nUse clean Markdown with headings, bold emphasis, bullet lists, tables when comparing data, and fenced code blocks with language tags for code. ");
        if (!StringsKt.isBlank(value.getCustomInstructions())) {
            sb.append("\nUser Custom Instructions:\n" + value.getCustomInstructions() + "\n");
        }
        if (!arrayListEmptyList.isEmpty()) {
            sb.append("\nSaved User Memories:\n" + CollectionsKt.joinToString$default(arrayListEmptyList, "\n", null, null, 0, null, null, 62, null) + "\n");
        }
        return sb.toString();
    }

    public final void sendMessage(String rawPrompt) {
        int activeSlot;
        String str;
        String str2;
        Intrinsics.checkNotNullParameter(rawPrompt, "rawPrompt");
        String string = StringsKt.trim((CharSequence) rawPrompt).toString();
        PendingAttachment value = this._pendingAttachment.getValue();
        if (StringsKt.isBlank(string) && value == null) {
            return;
        }
        if (this._isGenerating.getValue().booleanValue()) {
            stopGeneration();
        }
        DualModelQuotaSnapshot value2 = this.dualQuota.getValue();
        boolean zAreEqual = Intrinsics.areEqual(this.settings.getValue().getLanguage(), "fa");
        if (value2.isSuspended()) {
            this._chatError.setValue(zAreEqual ? "حساب کاربری شما موقتاً محدود شده است. با مدیر تماس بگیرید." : "Your account is currently suspended.");
            return;
        }
        if (!value2.isUnlimited() && !value2.getTrialActive() && value2.getTrialStartedMs() > 0) {
            MutableStateFlow<String> mutableStateFlow = this._chatError;
            if (zAreEqual) {
                str2 = "دوره رایگان ۵ روزه شما به پایان رسیده است. برای ادامه، کد معرف معتبر وارد کنید.";
            } else {
                str2 = "Your 5-day free trial has ended. Redeem a valid referral code to continue.";
            }
            mutableStateFlow.setValue(str2);
            return;
        }
        if (value2.getBothInCooldown()) {
            String remainingHms = ReferralHashUtil.INSTANCE.formatRemainingHms(value2.getSoonestCooldownMs());
            MutableStateFlow<String> mutableStateFlow2 = this._chatError;
            if (zAreEqual) {
                str = "سهمیه هر دو مدل به پایان رسیده است. زمان باقی\u200cمانده تا باز شدن مجدد: " + remainingHms;
            } else {
                str = "Both models are on cooldown. Soonest reset in: " + remainingHms;
            }
            mutableStateFlow2.setValue(str);
            return;
        }
        if (!value2.isUnlimited() && value2.getActiveStatus() == ModelSlotStatus.COOLDOWN) {
            activeSlot = value2.getActiveSlot() == 1 ? 2 : 1;
            BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new RadinViewModel$sendMessage$effectiveSlot$1(this, activeSlot, null), 3, null);
        } else {
            activeSlot = value2.getActiveSlot();
        }
        int i = activeSlot;
        String model2Id = i == 2 ? value2.getModel2Id() : value2.getModel1Id();
        MessageEntity value3 = this._editingMessage.getValue();
        this._editingMessage.setValue(null);
        this._pendingAttachment.setValue(null);
        this._chatError.setValue(null);
        this.chatJob = BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new C05431(string, SpeedMode.INSTANCE.fromId(this.settings.getValue().getSpeedMode()), this.activePersonality.getValue().getId(), value3, value, model2Id, value2, i, null), 3, null);
    }

    /* JADX INFO: renamed from: com.example.viewmodel.RadinViewModel$sendMessage$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: RadinViewModel.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 4, 0}, xi = 1328)
    @DebugMetadata(c = "com.example.viewmodel.RadinViewModel$sendMessage$1", f = "RadinViewModel.kt", i = {0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 2, 2, 2, 3, 3, 3, 4, 4, 4, 4, 4, 5, 5, 5, 5, 5, 6, 6, 6, 7, 7, 7, 7, 7, 7, 7, 8, 8, 8, 8, 8, 8, 8, 9, 9, 9, 9, 9, 9, 9, 10, 10, 10, 10, 10, 10, 10, 10, 10, 10, 11, 11, 11, 11, 11, 11, 11, 11, 11, 11, 11, 11, 11, 12, 12, 12, 12, 12, 12, 12, 12, 12, 12, 12, 12, 12, 12, 12, 13, 13, 13, 13, 13, 13, 13, 13, 13, 13, 13, 13, 13, 13, 13, 14, 14, 14, 14, 14, 14, 14, 14, 14, 14, 14, 14, 14, 14, 14, 14, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 16, 16, 16, 16, 16, 16, 16, 16, 16, 16, 16, 16, 16, 16, 16, 16, 16, 17, 17, 17, 17, 17, 17, 17, 17, 17, 17, 17, 17, 17, 17, 17, 17, 17, 18, 18, 18, 18, 18, 18, 18, 18, 18, 18, 18, 18, 18, 18, 18, 18, 18, 19, 19, 19, 19, 19, 19, 19, 19, 19, 19, 19, 19, 19, 19, 19, 19, 19, 19}, l = {596, 598, 603, 604, 618, 620, 624, 642, 645, 649, 661, 677, 691, 693, 694, 696, 698, 699, 702, 706}, m = "invokeSuspend", n = {"$this$launch", "convId", LinkHeader.Parameters.Title, "entity", "now", "$this$launch", "convId", LinkHeader.Parameters.Title, "entity", "now", "$this$launch", "convId", "now", "$this$launch", "convId", "now", "$this$launch", "convId", "userMsgId", "userMsg", "now", "$this$launch", "convId", "userMsgId", "userMsg", "now", "$this$launch", "convId", "now", "$this$launch", "convId", "allMsgs", "historyMsgs", "sdkHistory", "uri", "now", "$this$launch", "convId", "allMsgs", "historyMsgs", "sdkHistory", "uri", "now", "$this$launch", "convId", "allMsgs", "historyMsgs", "sdkHistory", "uri", "now", "$this$launch", "convId", "allMsgs", "historyMsgs", "sdkHistory", "bitmap", "pdfBytes", "pdfMime", "textSnippet", "now", "$this$launch", "convId", "allMsgs", "historyMsgs", "sdkHistory", "bitmap", "pdfBytes", "pdfMime", "textSnippet", "systemPrompt", "finalPrompt", "finalReply", "now", "$this$launch", "convId", "allMsgs", "historyMsgs", "sdkHistory", "bitmap", "pdfBytes", "pdfMime", "textSnippet", "systemPrompt", "finalPrompt", "finalReply", "modelMsgId", "modelMsg", "now", "$this$launch", "convId", "allMsgs", "historyMsgs", "sdkHistory", "bitmap", "pdfBytes", "pdfMime", "textSnippet", "systemPrompt", "finalPrompt", "finalReply", "modelMsgId", "modelMsg", "now", "$this$launch", "convId", "allMsgs", "historyMsgs", "sdkHistory", "bitmap", "pdfBytes", "pdfMime", "textSnippet", "systemPrompt", "finalPrompt", "finalReply", "modelMsgId", "modelMsg", "now", "totalMsgs", "$this$launch", "convId", "allMsgs", "historyMsgs", "sdkHistory", "bitmap", "pdfBytes", "pdfMime", "textSnippet", "systemPrompt", "finalPrompt", "finalReply", "modelMsgId", "modelMsg", "conv", "now", "totalMsgs", "$this$launch", "convId", "allMsgs", "historyMsgs", "sdkHistory", "bitmap", "pdfBytes", "pdfMime", "textSnippet", "systemPrompt", "finalPrompt", "finalReply", "modelMsgId", "modelMsg", "conv", "now", "totalMsgs", "$this$launch", "convId", "allMsgs", "historyMsgs", "sdkHistory", "bitmap", "pdfBytes", "pdfMime", "textSnippet", "systemPrompt", "finalPrompt", "finalReply", "modelMsgId", "modelMsg", "conv", "now", "totalMsgs", "$this$launch", "convId", "allMsgs", "historyMsgs", "sdkHistory", "bitmap", "pdfBytes", "pdfMime", "textSnippet", "systemPrompt", "finalPrompt", "finalReply", "modelMsgId", "modelMsg", "conv", "now", "totalMsgs", "$this$launch", "convId", "allMsgs", "historyMsgs", "sdkHistory", "bitmap", "pdfBytes", "pdfMime", "textSnippet", "systemPrompt", "finalPrompt", "finalReply", "modelMsgId", "modelMsg", "conv", "currentSub", "now", "totalMsgs"}, nl = {597, 602, 604, 606, 619, 624, 625, 644, 646, ProgressIndicatorKt.SecondLineHeadDelay, 662, 682, 693, 694, 695, 697, 699, 702, 705, 711}, s = {"L$0", "L$1", "L$2", "L$3", "J$0", "L$0", "L$1", "L$2", "L$3", "J$0", "L$0", "L$1", "J$0", "L$0", "L$1", "J$0", "L$0", "L$1", "L$2", "L$3", "J$0", "L$0", "L$1", "L$2", "L$3", "J$0", "L$0", "L$1", "J$0", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "J$0", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "J$0", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "J$0", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "J$0", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "L$9", "L$10", "L$11", "J$0", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "L$9", "L$10", "L$11", "L$12", "L$13", "J$0", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "L$9", "L$10", "L$11", "L$12", "L$13", "J$0", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "L$9", "L$10", "L$11", "L$12", "L$13", "J$0", "I$0", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "L$9", "L$10", "L$11", "L$12", "L$13", "L$14", "J$0", "I$0", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "L$9", "L$10", "L$11", "L$12", "L$13", "L$14", "J$0", "I$0", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "L$9", "L$10", "L$11", "L$12", "L$13", "L$14", "J$0", "I$0", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "L$9", "L$10", "L$11", "L$12", "L$13", "L$14", "J$0", "I$0", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "L$9", "L$10", "L$11", "L$12", "L$13", "L$14", "L$15", "J$0", "I$0"}, v = 2)
    static final class C05431 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ PendingAttachment $attachment;
        final /* synthetic */ MessageEntity $currentEditing;
        final /* synthetic */ String $effectiveModelId;
        final /* synthetic */ int $effectiveSlot;
        final /* synthetic */ String $personaId;
        final /* synthetic */ String $prompt;
        final /* synthetic */ DualModelQuotaSnapshot $quota;
        final /* synthetic */ SpeedMode $speedMode;
        int I$0;
        long J$0;
        private /* synthetic */ Object L$0;
        Object L$1;
        Object L$10;
        Object L$11;
        Object L$12;
        Object L$13;
        Object L$14;
        Object L$15;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        Object L$6;
        Object L$7;
        Object L$8;
        Object L$9;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C05431(String str, SpeedMode speedMode, String str2, MessageEntity messageEntity, PendingAttachment pendingAttachment, String str3, DualModelQuotaSnapshot dualModelQuotaSnapshot, int i, Continuation<? super C05431> continuation) {
            super(2, continuation);
            this.$prompt = str;
            this.$speedMode = speedMode;
            this.$personaId = str2;
            this.$currentEditing = messageEntity;
            this.$attachment = pendingAttachment;
            this.$effectiveModelId = str3;
            this.$quota = dualModelQuotaSnapshot;
            this.$effectiveSlot = i;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C05431 c05431 = RadinViewModel.this.new C05431(this.$prompt, this.$speedMode, this.$personaId, this.$currentEditing, this.$attachment, this.$effectiveModelId, this.$quota, this.$effectiveSlot, continuation);
            c05431.L$0 = obj;
            return c05431;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C05431) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code duplicated, block: B:102:0x066e  */
        /* JADX WARN: Code duplicated, block: B:103:0x0675  */
        /* JADX WARN: Code duplicated, block: B:106:0x067b  */
        /* JADX WARN: Code duplicated, block: B:107:0x0682  */
        /* JADX WARN: Code duplicated, block: B:110:0x0688  */
        /* JADX WARN: Code duplicated, block: B:111:0x068f  */
        /* JADX WARN: Code duplicated, block: B:117:0x06da  */
        /* JADX WARN: Code duplicated, block: B:119:0x06ee  */
        /* JADX WARN: Code duplicated, block: B:120:0x06f5  */
        /* JADX WARN: Code duplicated, block: B:124:0x071c  */
        /* JADX WARN: Code duplicated, block: B:126:0x0720 A[PHI: r0 r10
  0x0720: PHI (r0v121 java.lang.String) = (r0v109 java.lang.String), (r0v113 java.lang.String), (r0v115 java.lang.String), (r0v127 java.lang.String) binds: [B:95:0x0622, B:65:0x0454, B:125:0x071e, B:62:0x0421] A[DONT_GENERATE, DONT_INLINE]
  0x0720: PHI (r10v38 long) = (r10v88 long), (r10v89 long), (r10v90 long), (r10v91 long) binds: [B:95:0x0622, B:65:0x0454, B:125:0x071e, B:62:0x0421] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Code duplicated, block: B:131:0x0748  */
        /* JADX WARN: Code duplicated, block: B:132:0x0753  */
        /* JADX WARN: Code duplicated, block: B:136:0x0774  */
        /* JADX WARN: Code duplicated, block: B:139:0x0789  */
        /* JADX WARN: Code duplicated, block: B:147:0x07c0 A[Catch: Exception -> 0x08e3, TRY_LEAVE, TryCatch #10 {Exception -> 0x08e3, blocks: (B:145:0x07ba, B:147:0x07c0, B:155:0x080b, B:157:0x0817, B:165:0x086d), top: B:290:0x07ba }] */
        /* JADX WARN: Code duplicated, block: B:150:0x07fb  */
        /* JADX WARN: Code duplicated, block: B:155:0x080b A[Catch: Exception -> 0x08e3, TRY_ENTER, TryCatch #10 {Exception -> 0x08e3, blocks: (B:145:0x07ba, B:147:0x07c0, B:155:0x080b, B:157:0x0817, B:165:0x086d), top: B:290:0x07ba }] */
        /* JADX WARN: Code duplicated, block: B:157:0x0817 A[Catch: Exception -> 0x08e3, TRY_LEAVE, TryCatch #10 {Exception -> 0x08e3, blocks: (B:145:0x07ba, B:147:0x07c0, B:155:0x080b, B:157:0x0817, B:165:0x086d), top: B:290:0x07ba }] */
        /* JADX WARN: Code duplicated, block: B:160:0x0852  */
        /* JADX WARN: Code duplicated, block: B:165:0x086d A[Catch: Exception -> 0x08e3, TRY_ENTER, TRY_LEAVE, TryCatch #10 {Exception -> 0x08e3, blocks: (B:145:0x07ba, B:147:0x07c0, B:155:0x080b, B:157:0x0817, B:165:0x086d), top: B:290:0x07ba }] */
        /* JADX WARN: Code duplicated, block: B:168:0x08a8  */
        /* JADX WARN: Code duplicated, block: B:171:0x08b8 A[Catch: Exception -> 0x0808, TRY_LEAVE, TryCatch #5 {Exception -> 0x0808, blocks: (B:169:0x08ad, B:171:0x08b8, B:151:0x0800), top: B:280:0x0017 }] */
        /* JADX WARN: Code duplicated, block: B:179:0x0903 A[PHI: r1 r3 r10 r11 r13 r20
  0x0903: PHI (r1v7 ??) = (r1v216 ??), (r1v217 ??) binds: [B:178:0x08ed, B:170:0x08b6] A[DONT_GENERATE, DONT_INLINE]
  0x0903: PHI (r3v2 java.util.List) = (r3v0 java.util.List), (r3v80 java.util.List) binds: [B:178:0x08ed, B:170:0x08b6] A[DONT_GENERATE, DONT_INLINE]
  0x0903: PHI (r10v1 java.util.List) = (r10v0 java.util.List), (r10v55 java.util.List) binds: [B:178:0x08ed, B:170:0x08b6] A[DONT_GENERATE, DONT_INLINE]
  0x0903: PHI (r11v1 java.util.List) = (r11v0 java.util.List), (r11v26 java.util.List) binds: [B:178:0x08ed, B:170:0x08b6] A[DONT_GENERATE, DONT_INLINE]
  0x0903: PHI (r13v2 java.lang.String) = (r13v0 java.lang.String), (r13v49 java.lang.String) binds: [B:178:0x08ed, B:170:0x08b6] A[DONT_GENERATE, DONT_INLINE]
  0x0903: PHI (r20v3 java.lang.String) = (r20v1 java.lang.String), (r20v29 java.lang.String) binds: [B:178:0x08ed, B:170:0x08b6] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Code duplicated, block: B:182:0x090d  */
        /* JADX WARN: Code duplicated, block: B:185:0x0945  */
        /* JADX WARN: Code duplicated, block: B:186:0x0947  */
        /* JADX WARN: Code duplicated, block: B:189:0x0965  */
        /* JADX WARN: Code duplicated, block: B:192:0x0984 A[Catch: all -> 0x037d, Exception -> 0x0381, CancellationException -> 0x0387, TimeoutCancellationException -> 0x038b, TRY_LEAVE, TryCatch #14 {Exception -> 0x0381, blocks: (B:7:0x005e, B:10:0x00b4, B:13:0x010f, B:16:0x016d, B:19:0x01d6, B:22:0x0230, B:219:0x0bbb, B:221:0x0bc1, B:25:0x028b, B:215:0x0b40, B:28:0x02dd, B:211:0x0ade, B:32:0x0322, B:207:0x0a0f, B:35:0x0367, B:187:0x0957, B:190:0x0967, B:192:0x0984, B:195:0x098d, B:197:0x0996, B:203:0x09a3, B:196:0x0992, B:183:0x0916), top: B:280:0x0017 }] */
        /* JADX WARN: Code duplicated, block: B:195:0x098d A[Catch: all -> 0x037d, Exception -> 0x0381, CancellationException -> 0x0387, TimeoutCancellationException -> 0x038b, TRY_ENTER, TryCatch #14 {Exception -> 0x0381, blocks: (B:7:0x005e, B:10:0x00b4, B:13:0x010f, B:16:0x016d, B:19:0x01d6, B:22:0x0230, B:219:0x0bbb, B:221:0x0bc1, B:25:0x028b, B:215:0x0b40, B:28:0x02dd, B:211:0x0ade, B:32:0x0322, B:207:0x0a0f, B:35:0x0367, B:187:0x0957, B:190:0x0967, B:192:0x0984, B:195:0x098d, B:197:0x0996, B:203:0x09a3, B:196:0x0992, B:183:0x0916), top: B:280:0x0017 }] */
        /* JADX WARN: Code duplicated, block: B:196:0x0992 A[Catch: all -> 0x037d, Exception -> 0x0381, CancellationException -> 0x0387, TimeoutCancellationException -> 0x038b, TryCatch #14 {Exception -> 0x0381, blocks: (B:7:0x005e, B:10:0x00b4, B:13:0x010f, B:16:0x016d, B:19:0x01d6, B:22:0x0230, B:219:0x0bbb, B:221:0x0bc1, B:25:0x028b, B:215:0x0b40, B:28:0x02dd, B:211:0x0ade, B:32:0x0322, B:207:0x0a0f, B:35:0x0367, B:187:0x0957, B:190:0x0967, B:192:0x0984, B:195:0x098d, B:197:0x0996, B:203:0x09a3, B:196:0x0992, B:183:0x0916), top: B:280:0x0017 }] */
        /* JADX WARN: Code duplicated, block: B:199:0x099a  */
        /* JADX WARN: Code duplicated, block: B:200:0x099b  */
        /* JADX WARN: Code duplicated, block: B:201:0x099e  */
        /* JADX WARN: Code duplicated, block: B:205:0x09fd  */
        /* JADX WARN: Code duplicated, block: B:206:0x09ff  */
        /* JADX WARN: Code duplicated, block: B:209:0x0acd  */
        /* JADX WARN: Code duplicated, block: B:210:0x0acf  */
        /* JADX WARN: Code duplicated, block: B:213:0x0b37  */
        /* JADX WARN: Code duplicated, block: B:214:0x0b39  */
        /* JADX WARN: Code duplicated, block: B:217:0x0ba3  */
        /* JADX WARN: Code duplicated, block: B:218:0x0ba5  */
        /* JADX WARN: Code duplicated, block: B:221:0x0bc1 A[Catch: all -> 0x037d, Exception -> 0x0381, CancellationException -> 0x0387, TimeoutCancellationException -> 0x038b, TRY_LEAVE, TryCatch #14 {Exception -> 0x0381, blocks: (B:7:0x005e, B:10:0x00b4, B:13:0x010f, B:16:0x016d, B:19:0x01d6, B:22:0x0230, B:219:0x0bbb, B:221:0x0bc1, B:25:0x028b, B:215:0x0b40, B:28:0x02dd, B:211:0x0ade, B:32:0x0322, B:207:0x0a0f, B:35:0x0367, B:187:0x0957, B:190:0x0967, B:192:0x0984, B:195:0x098d, B:197:0x0996, B:203:0x09a3, B:196:0x0992, B:183:0x0916), top: B:280:0x0017 }] */
        /* JADX WARN: Code duplicated, block: B:225:0x0c44  */
        /* JADX WARN: Code duplicated, block: B:226:0x0c46  */
        /* JADX WARN: Code duplicated, block: B:229:0x0c66 A[Catch: all -> 0x037d, CancellationException -> 0x0387, TimeoutCancellationException -> 0x038b, Exception -> 0x0d96, TryCatch #2 {Exception -> 0x0d96, blocks: (B:246:0x0e3f, B:248:0x0e4d, B:242:0x0db7, B:233:0x0ce5, B:227:0x0c54, B:229:0x0c66, B:223:0x0bef), top: B:281:0x0bef }] */
        /* JADX WARN: Code duplicated, block: B:231:0x0cd6  */
        /* JADX WARN: Code duplicated, block: B:232:0x0cd8  */
        /* JADX WARN: Code duplicated, block: B:235:0x0d5f  */
        /* JADX WARN: Code duplicated, block: B:236:0x0d61  */
        /* JADX WARN: Code duplicated, block: B:238:0x0d89  */
        /* JADX WARN: Code duplicated, block: B:241:0x0d99  */
        /* JADX WARN: Code duplicated, block: B:244:0x0e34  */
        /* JADX WARN: Code duplicated, block: B:245:0x0e36  */
        /* JADX WARN: Code duplicated, block: B:248:0x0e4d A[Catch: all -> 0x037d, CancellationException -> 0x0387, TimeoutCancellationException -> 0x038b, Exception -> 0x0d96, TRY_LEAVE, TryCatch #2 {Exception -> 0x0d96, blocks: (B:246:0x0e3f, B:248:0x0e4d, B:242:0x0db7, B:233:0x0ce5, B:227:0x0c54, B:229:0x0c66, B:223:0x0bef), top: B:281:0x0bef }] */
        /* JADX WARN: Code duplicated, block: B:252:0x0ee5  */
        /* JADX WARN: Code duplicated, block: B:258:0x0ef0  */
        /* JADX WARN: Code duplicated, block: B:261:0x0f03 A[Catch: TimeoutCancellationException -> 0x038c, Exception -> 0x0eeb, CancellationException -> 0x0eed, all -> 0x0fdf, TRY_LEAVE, TryCatch #13 {all -> 0x0fdf, blocks: (B:253:0x0ee6, B:259:0x0ef1, B:261:0x0f03, B:268:0x0f9b, B:272:0x0fb8, B:263:0x0f64, B:266:0x0f76, B:267:0x0f9a), top: B:280:0x0017 }] */
        /* JADX WARN: Code duplicated, block: B:265:0x0f74  */
        /* JADX WARN: Code duplicated, block: B:270:0x0fb3  */
        /* JADX WARN: Code duplicated, block: B:271:0x0fb6  */
        /* JADX WARN: Code duplicated, block: B:287:0x07a5 A[EXC_TOP_SPLITTER, SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:296:0x078b A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:61:0x041e A[PHI: r0 r2 r10
  0x041e: PHI (r0v128 java.lang.String) = (r0v121 java.lang.String), (r0v168 java.lang.String) binds: [B:127:0x073b, B:60:0x0411] A[DONT_GENERATE, DONT_INLINE]
  0x041e: PHI (r2v120 java.lang.Object) = (r2v117 java.lang.Object), (r2v129 java.lang.Object) binds: [B:127:0x073b, B:60:0x0411] A[DONT_GENERATE, DONT_INLINE]
  0x041e: PHI (r10v40 long) = (r10v86 long), (r10v87 long) binds: [B:127:0x073b, B:60:0x0411] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Code duplicated, block: B:64:0x0450 A[PHI: r0 r2 r10 r13
  0x0450: PHI (r0v114 com.example.data.local.MessageEntity) = (r0v102 com.example.data.local.MessageEntity), (r0v120 com.example.data.local.MessageEntity) binds: [B:113:0x06c4, B:63:0x043d] A[DONT_GENERATE, DONT_INLINE]
  0x0450: PHI (r2v102 java.lang.String) = (r2v89 java.lang.String), (r2v114 java.lang.String) binds: [B:113:0x06c4, B:63:0x043d] A[DONT_GENERATE, DONT_INLINE]
  0x0450: PHI (r10v36 long) = (r10v92 long), (r10v93 long) binds: [B:113:0x06c4, B:63:0x043d] A[DONT_GENERATE, DONT_INLINE]
  0x0450: PHI (r13v36 java.lang.String) = (r13v33 java.lang.String), (r13v38 java.lang.String) binds: [B:113:0x06c4, B:63:0x043d] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Code duplicated, block: B:83:0x0591  */
        /* JADX WARN: Code duplicated, block: B:86:0x05d4  */
        /* JADX WARN: Code duplicated, block: B:91:0x05df  */
        /* JADX WARN: Code duplicated, block: B:94:0x0606 A[PHI: r0 r10
  0x0606: PHI (r0v109 java.lang.String) = (r0v101 java.lang.String), (r0v111 java.lang.String) binds: [B:92:0x0602, B:66:0x0461] A[DONT_GENERATE, DONT_INLINE]
  0x0606: PHI (r10v33 long) = (r10v94 long), (r10v95 long) binds: [B:92:0x0602, B:66:0x0461] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Code duplicated, block: B:97:0x0626  */
        /* JADX WARN: Code duplicated, block: B:99:0x065e  */
        /* JADX WARN: Code restructure failed: missing block: B:122:0x0718, code lost:
        
            if (r21.m8652saveMessagebMdYcbs(r22, r23, "user", r25, r26, r27, r6) == r8) goto L251;
         */
        /* JADX WARN: Code restructure failed: missing block: B:84:0x05d0, code lost:
        
            if (r6.this$0.cloudRepo.m8654upsertConversationbMdYcbs(r22, r23, r6.$speedMode.getId(), (java.lang.String) r6.this$0._activeProjectId.getValue(), 0, r6.$personaId, r6) == r8) goto L251;
         */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r10v2, types: [long] */
        /* JADX WARN: Type inference failed for: r10v3 */
        /* JADX WARN: Type inference failed for: r10v4, types: [long] */
        /* JADX WARN: Type inference failed for: r10v5, types: [long] */
        /* JADX WARN: Type inference failed for: r10v51 */
        /* JADX WARN: Type inference failed for: r10v6, types: [long] */
        /* JADX WARN: Type inference failed for: r10v60 */
        /* JADX WARN: Type inference failed for: r10v63 */
        /* JADX WARN: Type inference failed for: r10v66 */
        /* JADX WARN: Type inference failed for: r10v69 */
        /* JADX WARN: Type inference failed for: r10v7, types: [long] */
        /* JADX WARN: Type inference failed for: r10v81 */
        /* JADX WARN: Type inference failed for: r10v82 */
        /* JADX WARN: Type inference failed for: r10v83 */
        /* JADX WARN: Type inference failed for: r10v84 */
        /* JADX WARN: Type inference failed for: r10v85 */
        /* JADX WARN: Type inference failed for: r13v20 */
        /* JADX WARN: Type inference failed for: r13v21, types: [long] */
        /* JADX WARN: Type inference failed for: r13v22, types: [long] */
        /* JADX WARN: Type inference failed for: r13v23, types: [long] */
        /* JADX WARN: Type inference failed for: r13v25, types: [long] */
        /* JADX WARN: Type inference failed for: r13v27 */
        /* JADX WARN: Type inference failed for: r13v28, types: [long] */
        /* JADX WARN: Type inference failed for: r13v65 */
        /* JADX WARN: Type inference failed for: r13v68 */
        /* JADX WARN: Type inference failed for: r13v71 */
        /* JADX WARN: Type inference failed for: r13v76 */
        /* JADX WARN: Type inference failed for: r13v77 */
        /* JADX WARN: Type inference failed for: r13v78 */
        /* JADX WARN: Type inference failed for: r13v79 */
        /* JADX WARN: Type inference failed for: r13v80 */
        /* JADX WARN: Type inference failed for: r13v81 */
        /* JADX WARN: Type inference failed for: r15v10, types: [java.lang.Object] */
        /* JADX WARN: Type inference failed for: r15v11 */
        /* JADX WARN: Type inference failed for: r15v24 */
        /* JADX WARN: Type inference failed for: r15v25 */
        /* JADX WARN: Type inference failed for: r15v26, types: [java.lang.Object] */
        /* JADX WARN: Type inference failed for: r15v29 */
        /* JADX WARN: Type inference failed for: r15v30, types: [java.lang.Object] */
        /* JADX WARN: Type inference failed for: r15v31 */
        /* JADX WARN: Type inference failed for: r15v32, types: [java.lang.Object] */
        /* JADX WARN: Type inference failed for: r15v56 */
        /* JADX WARN: Type inference failed for: r15v59 */
        /* JADX WARN: Type inference failed for: r15v6 */
        /* JADX WARN: Type inference failed for: r15v62 */
        /* JADX WARN: Type inference failed for: r15v74 */
        /* JADX WARN: Type inference failed for: r15v75 */
        /* JADX WARN: Type inference failed for: r15v76 */
        /* JADX WARN: Type inference failed for: r15v77 */
        /* JADX WARN: Type inference failed for: r15v78 */
        /* JADX WARN: Type inference failed for: r15v79 */
        /* JADX WARN: Type inference failed for: r15v80 */
        /* JADX WARN: Type inference failed for: r15v81 */
        /* JADX WARN: Type inference failed for: r15v9, types: [java.lang.Object] */
        /* JADX WARN: Type inference failed for: r17v2 */
        /* JADX WARN: Type inference failed for: r17v4 */
        /* JADX WARN: Type inference failed for: r17v7 */
        /* JADX WARN: Type inference failed for: r1v0, types: [java.lang.String] */
        /* JADX WARN: Type inference failed for: r1v10 */
        /* JADX WARN: Type inference failed for: r1v102 */
        /* JADX WARN: Type inference failed for: r1v105 */
        /* JADX WARN: Type inference failed for: r1v108 */
        /* JADX WARN: Type inference failed for: r1v109 */
        /* JADX WARN: Type inference failed for: r1v11 */
        /* JADX WARN: Type inference failed for: r1v213 */
        /* JADX WARN: Type inference failed for: r1v214 */
        /* JADX WARN: Type inference failed for: r1v215 */
        /* JADX WARN: Type inference failed for: r1v216 */
        /* JADX WARN: Type inference failed for: r1v217 */
        /* JADX WARN: Type inference failed for: r1v218 */
        /* JADX WARN: Type inference failed for: r1v219 */
        /* JADX WARN: Type inference failed for: r1v5 */
        /* JADX WARN: Type inference failed for: r1v6 */
        /* JADX WARN: Type inference failed for: r1v7 */
        /* JADX WARN: Type inference failed for: r1v8, types: [java.lang.Object] */
        /* JADX WARN: Type inference failed for: r21v2, types: [com.example.data.remote.GeminiEngine] */
        /* JADX WARN: Type inference failed for: r24v3, types: [java.lang.Object] */
        /* JADX WARN: Type inference failed for: r28v0 */
        /* JADX WARN: Type inference failed for: r28v1, types: [java.lang.Object, java.lang.String] */
        /* JADX WARN: Type inference failed for: r28v19 */
        /* JADX WARN: Type inference failed for: r37v1 */
        /* JADX WARN: Type inference failed for: r37v2, types: [java.lang.Object] */
        /* JADX WARN: Type inference failed for: r37v3 */
        /* JADX WARN: Type inference failed for: r9v0, types: [java.lang.String] */
        /* JADX WARN: Type inference failed for: r9v1 */
        /* JADX WARN: Type inference failed for: r9v28 */
        /* JADX WARN: Type inference failed for: r9v29, types: [java.lang.Object] */
        /* JADX WARN: Type inference failed for: r9v4, types: [com.example.viewmodel.RadinViewModel$sendMessage$1] */
        /* JADX WARN: Type inference failed for: r9v45 */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r44) throws java.lang.Throwable {
            /*
                Method dump skipped, instruction units count: 4136
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.example.viewmodel.RadinViewModel.C05431.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invokeSuspend$lambda$2$0(MessageEntity messageEntity, Content.Builder builder) {
            builder.addText(messageEntity.getText());
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: com.example.viewmodel.RadinViewModel$sendMessage$1$3, reason: invalid class name */
        /* JADX INFO: compiled from: RadinViewModel.kt */
        @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 4, 0}, xi = 1328)
        @DebugMetadata(c = "com.example.viewmodel.RadinViewModel$sendMessage$1$3", f = "RadinViewModel.kt", i = {}, l = {723}, m = "invokeSuspend", n = {}, nl = {724}, s = {}, v = 2)
        static final class AnonymousClass3 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            final /* synthetic */ String $effectiveModelId;
            final /* synthetic */ String $msg;
            int label;
            final /* synthetic */ RadinViewModel this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            AnonymousClass3(RadinViewModel radinViewModel, String str, String str2, Continuation<? super AnonymousClass3> continuation) {
                super(2, continuation);
                this.this$0 = radinViewModel;
                this.$effectiveModelId = str;
                this.$msg = str2;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new AnonymousClass3(this.this$0, this.$effectiveModelId, this.$msg, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                return ((AnonymousClass3) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    this.label = 1;
                    if (this.this$0.getSubRepo().logServiceError(this.$effectiveModelId, this.$msg, "WARN", this.this$0.userEmail, (CloudSubscription) this.this$0._subscription.getValue(), this) == coroutine_suspended) {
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
        }

        /* JADX INFO: renamed from: com.example.viewmodel.RadinViewModel$sendMessage$1$4, reason: invalid class name */
        /* JADX INFO: compiled from: RadinViewModel.kt */
        @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 4, 0}, xi = 1328)
        @DebugMetadata(c = "com.example.viewmodel.RadinViewModel$sendMessage$1$4", f = "RadinViewModel.kt", i = {}, l = {733}, m = "invokeSuspend", n = {}, nl = {734}, s = {}, v = 2)
        static final class AnonymousClass4 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            final /* synthetic */ String $effectiveModelId;
            final /* synthetic */ String $msg;
            int label;
            final /* synthetic */ RadinViewModel this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            AnonymousClass4(RadinViewModel radinViewModel, String str, String str2, Continuation<? super AnonymousClass4> continuation) {
                super(2, continuation);
                this.this$0 = radinViewModel;
                this.$effectiveModelId = str;
                this.$msg = str2;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new AnonymousClass4(this.this$0, this.$effectiveModelId, this.$msg, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                return ((AnonymousClass4) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    this.label = 1;
                    if (this.this$0.getSubRepo().logServiceError(this.$effectiveModelId, this.$msg, "ERROR", this.this$0.userEmail, (CloudSubscription) this.this$0._subscription.getValue(), this) == coroutine_suspended) {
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
        }
    }

    /* JADX INFO: renamed from: com.example.viewmodel.RadinViewModel$regenerateLastResponse$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: RadinViewModel.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 4, 0}, xi = 1328)
    @DebugMetadata(c = "com.example.viewmodel.RadinViewModel$regenerateLastResponse$1", f = "RadinViewModel.kt", i = {1, 1}, l = {745, 747}, m = "invokeSuspend", n = {"msgs", "lastUser"}, nl = {746, 748}, s = {"L$0", "L$1"}, v = 2)
    static final class C05351 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $convId;
        Object L$0;
        Object L$1;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C05351(String str, Continuation<? super C05351> continuation) {
            super(2, continuation);
            this.$convId = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return RadinViewModel.this.new C05351(this.$convId, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C05351) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objPrevious;
            MessageEntity messageEntity;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                this.label = 1;
                obj = RadinViewModel.this.messageDao.getMessages(this.$convId, this);
                if (obj != coroutine_suspended) {
                }
                return coroutine_suspended;
            }
            if (i == 1) {
                ResultKt.throwOnFailure(obj);
            } else {
                if (i != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                messageEntity = (MessageEntity) this.L$1;
                ResultKt.throwOnFailure(obj);
            }
            RadinViewModel.this.sendMessage(messageEntity.getText());
            return Unit.INSTANCE;
            List list = (List) obj;
            ListIterator listIterator = list.listIterator(list.size());
            do {
                if (!listIterator.hasPrevious()) {
                    objPrevious = null;
                    break;
                }
                objPrevious = listIterator.previous();
            } while (!Intrinsics.areEqual(((MessageEntity) objPrevious).getRole(), "user"));
            MessageEntity messageEntity2 = (MessageEntity) objPrevious;
            if (messageEntity2 == null) {
                return Unit.INSTANCE;
            }
            this.L$0 = SpillingKt.nullOutSpilledVariable(list);
            this.L$1 = messageEntity2;
            this.label = 2;
            if (RadinViewModel.this.messageDao.deleteAfter(this.$convId, messageEntity2.getCreatedAt(), this) != coroutine_suspended) {
                messageEntity = messageEntity2;
                RadinViewModel.this.sendMessage(messageEntity.getText());
                return Unit.INSTANCE;
            }
            return coroutine_suspended;
        }
    }

    public final void regenerateLastResponse() {
        String value = this._activeConversationId.getValue();
        if (value == null) {
            return;
        }
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new C05351(value, null), 3, null);
    }

    /* JADX INFO: renamed from: com.example.viewmodel.RadinViewModel$generateImage$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: RadinViewModel.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 4, 0}, xi = 1328)
    @DebugMetadata(c = "com.example.viewmodel.RadinViewModel$generateImage$1", f = "RadinViewModel.kt", i = {0, 1, 1, 2, 2, 2, 2, 3, 3, 3, 3}, l = {765, 766, 768, 779}, m = "invokeSuspend", n = {"fullPrompt", "fullPrompt", "bitmap", "fullPrompt", "bitmap", "file", "itemId", "fullPrompt", "bitmap", "file", "itemId"}, nl = {766, 767, 779, 780}, s = {"L$0", "L$0", "L$1", "L$0", "L$1", "L$2", "L$3", "L$0", "L$1", "L$2", "L$3"}, v = 2)
    static final class C05261 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ ImageAspectOption $aspectOption;
        final /* synthetic */ ImageModelOption $modelOption;
        final /* synthetic */ String $prompt;
        final /* synthetic */ ImageSizeOption $sizeOption;
        final /* synthetic */ String $stylePreset;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C05261(String str, String str2, ImageModelOption imageModelOption, ImageAspectOption imageAspectOption, ImageSizeOption imageSizeOption, Continuation<? super C05261> continuation) {
            super(2, continuation);
            this.$stylePreset = str;
            this.$prompt = str2;
            this.$modelOption = imageModelOption;
            this.$aspectOption = imageAspectOption;
            this.$sizeOption = imageSizeOption;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return RadinViewModel.this.new C05261(this.$stylePreset, this.$prompt, this.$modelOption, this.$aspectOption, this.$sizeOption, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C05261) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code duplicated, block: B:35:0x017e  */
        /* JADX WARN: Code duplicated, block: B:36:0x017f  */
        /* JADX WARN: Code duplicated, block: B:40:0x01a2  */
        /* JADX WARN: Code duplicated, block: B:43:0x01d0  */
        /* JADX WARN: Code duplicated, block: B:44:0x01d3  */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            String str;
            Object objGenerateImage$default;
            Bitmap bitmap;
            Object objSaveBitmapToLibrary;
            File file;
            String str2;
            LibraryDao libraryDao;
            String str3;
            String id;
            String strTake;
            String label;
            String label2;
            String modelId;
            String str4;
            String str5;
            File file2;
            String str6;
            Bitmap bitmap2;
            RadinViewModel radinViewModel;
            String str7;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            try {
                if (i != 0) {
                    if (i == 1) {
                        String str8 = (String) this.L$0;
                        ResultKt.throwOnFailure(obj);
                        str = str8;
                        objGenerateImage$default = obj;
                    } else {
                        if (i == 2) {
                            bitmap = (Bitmap) this.L$1;
                            String str9 = (String) this.L$0;
                            ResultKt.throwOnFailure(obj);
                            str = str9;
                            objSaveBitmapToLibrary = obj;
                            file = (File) objSaveBitmapToLibrary;
                            String string = UUID.randomUUID().toString();
                            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                            str2 = "img_" + StringsKt.take(string, 12);
                            libraryDao = RadinViewModel.this.libraryDao;
                            str3 = RadinViewModel.this.userId;
                            id = LibraryItemType.IMAGE.getId();
                            strTake = StringsKt.take(this.$prompt, 48);
                            label = this.$aspectOption.getLabel();
                            label2 = this.$sizeOption.getLabel();
                            modelId = this.$modelOption.getModelId();
                            str4 = str;
                            this.L$0 = SpillingKt.nullOutSpilledVariable(str4);
                            this.L$1 = bitmap;
                            this.L$2 = file;
                            this.L$3 = str2;
                            this.label = 3;
                            if (libraryDao.upsert(new LibraryItemEntity(str2, str3, id, strTake, label + " • " + label2 + " • " + modelId, file.getAbsolutePath(), "image/png", 0L, 128, null), this) == coroutine_suspended) {
                                str5 = str4;
                                file2 = file;
                                str6 = str2;
                                this.L$0 = SpillingKt.nullOutSpilledVariable(str5);
                                this.L$1 = bitmap;
                                this.L$2 = file2;
                                this.L$3 = str6;
                                this.label = 4;
                                if (RadinViewModel.this.getSettingsPrefs().incrementImageUsage(this) != coroutine_suspended) {
                                    bitmap2 = bitmap;
                                }
                            }
                            return coroutine_suspended;
                        }
                        if (i == 3) {
                            str6 = (String) this.L$3;
                            file2 = (File) this.L$2;
                            bitmap = (Bitmap) this.L$1;
                            str5 = (String) this.L$0;
                            ResultKt.throwOnFailure(obj);
                            this.L$0 = SpillingKt.nullOutSpilledVariable(str5);
                            this.L$1 = bitmap;
                            this.L$2 = file2;
                            this.L$3 = str6;
                            this.label = 4;
                            if (RadinViewModel.this.getSettingsPrefs().incrementImageUsage(this) != coroutine_suspended) {
                                bitmap2 = bitmap;
                            }
                            return coroutine_suspended;
                        }
                        if (i != 4) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        str6 = (String) this.L$3;
                        file2 = (File) this.L$2;
                        bitmap2 = (Bitmap) this.L$1;
                        ResultKt.throwOnFailure(obj);
                    }
                    MutableStateFlow mutableStateFlow = RadinViewModel.this._imageGenState;
                    String absolutePath = file2.getAbsolutePath();
                    Intrinsics.checkNotNullExpressionValue(absolutePath, "getAbsolutePath(...)");
                    mutableStateFlow.setValue(new ToolResultState.ImageSuccess(bitmap2, absolutePath, str6));
                    radinViewModel = RadinViewModel.this;
                    if (Intrinsics.areEqual(radinViewModel.getSettings().getValue().getLanguage(), "fa")) {
                        str7 = "تصویر آماده شد";
                    } else {
                        str7 = "Image Generated";
                    }
                    radinViewModel.notifyMediaDone(str7, StringsKt.take(this.$prompt, 50));
                    return Unit.INSTANCE;
                }
                ResultKt.throwOnFailure(obj);
                RadinViewModel.this._imageGenState.setValue(ToolResultState.Loading.INSTANCE);
                boolean zIsBlank = StringsKt.isBlank(this.$stylePreset);
                str = this.$prompt;
                if (!zIsBlank) {
                    str = str + ", " + this.$stylePreset + " style, ultra detailed, high quality";
                }
                this.L$0 = SpillingKt.nullOutSpilledVariable(str);
                this.label = 1;
                objGenerateImage$default = GeminiEngine.generateImage$default(RadinViewModel.this.getGemini(), str, this.$modelOption, this.$aspectOption, this.$sizeOption, null, this, 16, null);
                if (objGenerateImage$default == coroutine_suspended) {
                }
                return coroutine_suspended;
                bitmap = (Bitmap) objGenerateImage$default;
                this.L$0 = SpillingKt.nullOutSpilledVariable(str);
                this.L$1 = bitmap;
                this.label = 2;
                objSaveBitmapToLibrary = MediaStorageHelper.INSTANCE.saveBitmapToLibrary(RadinViewModel.this.appContext, bitmap, "radin_art", this);
                if (objSaveBitmapToLibrary != coroutine_suspended) {
                    file = (File) objSaveBitmapToLibrary;
                    String string2 = UUID.randomUUID().toString();
                    Intrinsics.checkNotNullExpressionValue(string2, "toString(...)");
                    str2 = "img_" + StringsKt.take(string2, 12);
                    libraryDao = RadinViewModel.this.libraryDao;
                    str3 = RadinViewModel.this.userId;
                    id = LibraryItemType.IMAGE.getId();
                    strTake = StringsKt.take(this.$prompt, 48);
                    label = this.$aspectOption.getLabel();
                    label2 = this.$sizeOption.getLabel();
                    modelId = this.$modelOption.getModelId();
                    str4 = str;
                    this.L$0 = SpillingKt.nullOutSpilledVariable(str4);
                    this.L$1 = bitmap;
                    this.L$2 = file;
                    this.L$3 = str2;
                    this.label = 3;
                    if (libraryDao.upsert(new LibraryItemEntity(str2, str3, id, strTake, label + " • " + label2 + " • " + modelId, file.getAbsolutePath(), "image/png", 0L, 128, null), this) == coroutine_suspended) {
                        str5 = str4;
                        file2 = file;
                        str6 = str2;
                        this.L$0 = SpillingKt.nullOutSpilledVariable(str5);
                        this.L$1 = bitmap;
                        this.L$2 = file2;
                        this.L$3 = str6;
                        this.label = 4;
                        if (RadinViewModel.this.getSettingsPrefs().incrementImageUsage(this) != coroutine_suspended) {
                            bitmap2 = bitmap;
                            MutableStateFlow mutableStateFlow2 = RadinViewModel.this._imageGenState;
                            String absolutePath2 = file2.getAbsolutePath();
                            Intrinsics.checkNotNullExpressionValue(absolutePath2, "getAbsolutePath(...)");
                            mutableStateFlow2.setValue(new ToolResultState.ImageSuccess(bitmap2, absolutePath2, str6));
                            radinViewModel = RadinViewModel.this;
                            if (Intrinsics.areEqual(radinViewModel.getSettings().getValue().getLanguage(), "fa")) {
                                str7 = "تصویر آماده شد";
                            } else {
                                str7 = "Image Generated";
                            }
                            radinViewModel.notifyMediaDone(str7, StringsKt.take(this.$prompt, 50));
                            return Unit.INSTANCE;
                        }
                    }
                }
                return coroutine_suspended;
            } catch (TimeoutCancellationException unused) {
                String str10 = Intrinsics.areEqual(RadinViewModel.this.getSettings().getValue().getLanguage(), "fa") ? "زمان تولید تصویر تمام شد (۶۵ ثانیه)." : "Image generation timed out.";
                RadinViewModel.this._imageGenState.setValue(new ToolResultState.Error(str10));
                RadinViewModel.this.notifyIfError(str10);
            } catch (CancellationException e) {
                throw e;
            } catch (Exception e2) {
                Log.e("RadinViewModel", "Image gen failed", e2);
                String localizedMessage = e2.getLocalizedMessage();
                if (localizedMessage == null) {
                    localizedMessage = "Image generation failed.";
                }
                RadinViewModel.this._imageGenState.setValue(new ToolResultState.Error(localizedMessage));
                RadinViewModel.this.notifyIfError(localizedMessage);
            }
        }
    }

    public final void generateImage(String prompt, String stylePreset, ImageModelOption modelOption, ImageAspectOption aspectOption, ImageSizeOption sizeOption) {
        Intrinsics.checkNotNullParameter(prompt, "prompt");
        Intrinsics.checkNotNullParameter(stylePreset, "stylePreset");
        Intrinsics.checkNotNullParameter(modelOption, "modelOption");
        Intrinsics.checkNotNullParameter(aspectOption, "aspectOption");
        Intrinsics.checkNotNullParameter(sizeOption, "sizeOption");
        if (StringsKt.isBlank(prompt)) {
            return;
        }
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new C05261(stylePreset, prompt, modelOption, aspectOption, sizeOption, null), 3, null);
    }

    /* JADX INFO: renamed from: com.example.viewmodel.RadinViewModel$generateVideoStoryboard$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: RadinViewModel.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 4, 0}, xi = 1328)
    @DebugMetadata(c = "com.example.viewmodel.RadinViewModel$generateVideoStoryboard$1", f = "RadinViewModel.kt", i = {0, 0, 0, 1, 1, 1, 1, 2, 2, 2, 2, 2, 2}, l = {826, 827, 829}, m = "invokeSuspend", n = {"lang", NotificationCompat.CATEGORY_SYSTEM, "request", "lang", NotificationCompat.CATEGORY_SYSTEM, "request", ContentType.Text.TYPE, "lang", NotificationCompat.CATEGORY_SYSTEM, "request", ContentType.Text.TYPE, "file", "id"}, nl = {827, 828, WindowSizeClass.WIDTH_DP_EXPANDED_LOWER_BOUND}, s = {"L$0", "L$1", "L$2", "L$0", "L$1", "L$2", "L$3", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5"}, v = 2)
    static final class C05281 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $aspectRatio;
        final /* synthetic */ int $durationSeconds;
        final /* synthetic */ String $prompt;
        final /* synthetic */ String $style;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C05281(String str, String str2, int i, String str3, Continuation<? super C05281> continuation) {
            super(2, continuation);
            this.$prompt = str;
            this.$style = str2;
            this.$durationSeconds = i;
            this.$aspectRatio = str3;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return RadinViewModel.this.new C05281(this.$prompt, this.$style, this.$durationSeconds, this.$aspectRatio, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C05281) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code duplicated, block: B:34:0x01e4  */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objGenerateSingleText$default;
            String str;
            String str2;
            String str3;
            String str4;
            Object objSaveTextToLibrary;
            String str5;
            File file;
            String str6;
            LibraryDao libraryDao;
            String str7;
            String id;
            String strTake;
            String str8;
            int i;
            String str9;
            String str10;
            String str11;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i2 = this.label;
            try {
                if (i2 != 0) {
                    if (i2 == 1) {
                        String str12 = (String) this.L$2;
                        String str13 = (String) this.L$1;
                        String str14 = (String) this.L$0;
                        ResultKt.throwOnFailure(obj);
                        str = str14;
                        str3 = str13;
                        str2 = str12;
                        objGenerateSingleText$default = obj;
                    } else {
                        if (i2 == 2) {
                            String str15 = (String) this.L$3;
                            str2 = (String) this.L$2;
                            str3 = (String) this.L$1;
                            str5 = (String) this.L$0;
                            ResultKt.throwOnFailure(obj);
                            str4 = str15;
                            objSaveTextToLibrary = obj;
                            file = (File) objSaveTextToLibrary;
                            String string = UUID.randomUUID().toString();
                            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                            str6 = "vid_" + StringsKt.take(string, 12);
                            libraryDao = RadinViewModel.this.libraryDao;
                            str7 = RadinViewModel.this.userId;
                            id = LibraryItemType.VIDEO_PLAN.getId();
                            strTake = StringsKt.take(this.$prompt, 48);
                            str8 = this.$style;
                            i = this.$durationSeconds;
                            str9 = this.$aspectRatio;
                            this.L$0 = SpillingKt.nullOutSpilledVariable(str5);
                            this.L$1 = SpillingKt.nullOutSpilledVariable(str3);
                            this.L$2 = SpillingKt.nullOutSpilledVariable(str2);
                            this.L$3 = str4;
                            this.L$4 = SpillingKt.nullOutSpilledVariable(file);
                            this.L$5 = str6;
                            this.label = 3;
                            if (libraryDao.upsert(new LibraryItemEntity(str6, str7, id, strTake, str8 + " • " + i + "s • " + str9, file.getAbsolutePath(), "text/markdown", 0L, 128, null), this) != coroutine_suspended) {
                                str10 = str4;
                                str11 = str6;
                            }
                            return coroutine_suspended;
                        }
                        if (i2 != 3) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        str11 = (String) this.L$5;
                        str10 = (String) this.L$3;
                        ResultKt.throwOnFailure(obj);
                    }
                    RadinViewModel.this._videoPlanState.setValue(new ToolResultState.TextSuccess(str10, str11));
                    return Unit.INSTANCE;
                }
                ResultKt.throwOnFailure(obj);
                RadinViewModel.this._videoPlanState.setValue(ToolResultState.Loading.INSTANCE);
                String str16 = Intrinsics.areEqual(RadinViewModel.this.getSettings().getValue().getLanguage(), "fa") ? "Persian (Farsi)" : "English";
                String str17 = "You are RADIN BOT's cinematic video director and storyboard architect. Output structured, production-ready Markdown in " + str16 + ".";
                String strTrimIndent = StringsKt.trimIndent("\n                    Create a detailed video production storyboard & scene breakdown for:\n                    Idea: " + this.$prompt + "\n                    Visual Style: " + this.$style + "\n                    Duration: " + this.$durationSeconds + "s\n                    Aspect Ratio: " + this.$aspectRatio + "\n\n                    Include:\n                    1. Title & Concept\n                    2. Shot-by-shot Scene Table (Timestamp, Visual Prompt, Camera Move, Lighting, Audio/SFX)\n                    3. Ready-to-use Google Veo video generation prompt for each scene\n                    4. Editing & Color Grading Notes\n                ");
                this.L$0 = SpillingKt.nullOutSpilledVariable(str16);
                this.L$1 = SpillingKt.nullOutSpilledVariable(str17);
                this.L$2 = SpillingKt.nullOutSpilledVariable(strTrimIndent);
                this.label = 1;
                objGenerateSingleText$default = GeminiEngine.generateSingleText$default(RadinViewModel.this.getGemini(), strTrimIndent, str17, SpeedMode.SMART, null, this, 8, null);
                if (objGenerateSingleText$default != coroutine_suspended) {
                    str = str16;
                    str2 = strTrimIndent;
                    str3 = str17;
                }
                return coroutine_suspended;
                str4 = (String) objGenerateSingleText$default;
                this.L$0 = SpillingKt.nullOutSpilledVariable(str);
                this.L$1 = SpillingKt.nullOutSpilledVariable(str3);
                this.L$2 = SpillingKt.nullOutSpilledVariable(str2);
                this.L$3 = str4;
                this.label = 2;
                objSaveTextToLibrary = MediaStorageHelper.INSTANCE.saveTextToLibrary(RadinViewModel.this.appContext, str4, "radin_video_plan", "md", this);
                if (objSaveTextToLibrary != coroutine_suspended) {
                    str5 = str;
                    file = (File) objSaveTextToLibrary;
                    String string2 = UUID.randomUUID().toString();
                    Intrinsics.checkNotNullExpressionValue(string2, "toString(...)");
                    str6 = "vid_" + StringsKt.take(string2, 12);
                    libraryDao = RadinViewModel.this.libraryDao;
                    str7 = RadinViewModel.this.userId;
                    id = LibraryItemType.VIDEO_PLAN.getId();
                    strTake = StringsKt.take(this.$prompt, 48);
                    str8 = this.$style;
                    i = this.$durationSeconds;
                    str9 = this.$aspectRatio;
                    this.L$0 = SpillingKt.nullOutSpilledVariable(str5);
                    this.L$1 = SpillingKt.nullOutSpilledVariable(str3);
                    this.L$2 = SpillingKt.nullOutSpilledVariable(str2);
                    this.L$3 = str4;
                    this.L$4 = SpillingKt.nullOutSpilledVariable(file);
                    this.L$5 = str6;
                    this.label = 3;
                    if (libraryDao.upsert(new LibraryItemEntity(str6, str7, id, strTake, str8 + " • " + i + "s • " + str9, file.getAbsolutePath(), "text/markdown", 0L, 128, null), this) != coroutine_suspended) {
                        str10 = str4;
                        str11 = str6;
                        RadinViewModel.this._videoPlanState.setValue(new ToolResultState.TextSuccess(str10, str11));
                        return Unit.INSTANCE;
                    }
                }
                return coroutine_suspended;
            } catch (CancellationException e) {
                throw e;
            } catch (Exception e2) {
                MutableStateFlow mutableStateFlow = RadinViewModel.this._videoPlanState;
                String localizedMessage = e2.getLocalizedMessage();
                if (localizedMessage == null) {
                    localizedMessage = "Storyboard generation failed.";
                }
                mutableStateFlow.setValue(new ToolResultState.Error(localizedMessage));
            }
        }
    }

    public final void generateVideoStoryboard(String prompt, String style, int durationSeconds, String aspectRatio) {
        Intrinsics.checkNotNullParameter(prompt, "prompt");
        Intrinsics.checkNotNullParameter(style, "style");
        Intrinsics.checkNotNullParameter(aspectRatio, "aspectRatio");
        if (StringsKt.isBlank(prompt)) {
            return;
        }
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new C05281(prompt, style, durationSeconds, aspectRatio, null), 3, null);
    }

    /* JADX INFO: renamed from: com.example.viewmodel.RadinViewModel$generateMusicPlan$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: RadinViewModel.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 4, 0}, xi = 1328)
    @DebugMetadata(c = "com.example.viewmodel.RadinViewModel$generateMusicPlan$1", f = "RadinViewModel.kt", i = {0, 0, 0, 1, 1, 1, 1, 2, 2, 2, 2, 2, 2}, l = {878, 879, 881}, m = "invokeSuspend", n = {"lang", NotificationCompat.CATEGORY_SYSTEM, "request", "lang", NotificationCompat.CATEGORY_SYSTEM, "request", ContentType.Text.TYPE, "lang", NotificationCompat.CATEGORY_SYSTEM, "request", ContentType.Text.TYPE, "file", "id"}, nl = {879, 880, 892}, s = {"L$0", "L$1", "L$2", "L$0", "L$1", "L$2", "L$3", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5"}, v = 2)
    static final class C05271 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ int $durationSeconds;
        final /* synthetic */ String $genre;
        final /* synthetic */ boolean $instrumentalOnly;
        final /* synthetic */ String $mood;
        final /* synthetic */ String $prompt;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C05271(String str, String str2, String str3, int i, boolean z, Continuation<? super C05271> continuation) {
            super(2, continuation);
            this.$prompt = str;
            this.$genre = str2;
            this.$mood = str3;
            this.$durationSeconds = i;
            this.$instrumentalOnly = z;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return RadinViewModel.this.new C05271(this.$prompt, this.$genre, this.$mood, this.$durationSeconds, this.$instrumentalOnly, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C05271) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code duplicated, block: B:38:0x0209  */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objGenerateSingleText$default;
            String str;
            String str2;
            String str3;
            String str4;
            Object objSaveTextToLibrary;
            String str5;
            LibraryDao libraryDao;
            LibraryItemEntity libraryItemEntity;
            String str6;
            String str7;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            try {
                if (i != 0) {
                    if (i == 1) {
                        String str8 = (String) this.L$2;
                        String str9 = (String) this.L$1;
                        String str10 = (String) this.L$0;
                        ResultKt.throwOnFailure(obj);
                        str = str10;
                        str3 = str9;
                        str2 = str8;
                        objGenerateSingleText$default = obj;
                    } else {
                        if (i == 2) {
                            String str11 = (String) this.L$3;
                            str2 = (String) this.L$2;
                            str3 = (String) this.L$1;
                            str5 = (String) this.L$0;
                            ResultKt.throwOnFailure(obj);
                            str4 = str11;
                            objSaveTextToLibrary = obj;
                            File file = (File) objSaveTextToLibrary;
                            String string = UUID.randomUUID().toString();
                            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                            String str12 = "mus_" + StringsKt.take(string, 12);
                            libraryDao = RadinViewModel.this.libraryDao;
                            libraryItemEntity = new LibraryItemEntity(str12, RadinViewModel.this.userId, LibraryItemType.MUSIC_PLAN.getId(), StringsKt.take(this.$prompt, 48), this.$genre + " • " + this.$mood + " • " + this.$durationSeconds + "s", file.getAbsolutePath(), "text/markdown", 0L, 128, null);
                            str6 = str12;
                            this.L$0 = SpillingKt.nullOutSpilledVariable(str5);
                            this.L$1 = SpillingKt.nullOutSpilledVariable(str3);
                            this.L$2 = SpillingKt.nullOutSpilledVariable(str2);
                            this.L$3 = str4;
                            this.L$4 = SpillingKt.nullOutSpilledVariable(file);
                            this.L$5 = str6;
                            this.label = 3;
                            if (libraryDao.upsert(libraryItemEntity, this) != coroutine_suspended) {
                                str7 = str4;
                            }
                            return coroutine_suspended;
                        }
                        if (i != 3) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        str6 = (String) this.L$5;
                        str7 = (String) this.L$3;
                        ResultKt.throwOnFailure(obj);
                    }
                    RadinViewModel.this._musicPlanState.setValue(new ToolResultState.TextSuccess(str7, str6));
                    return Unit.INSTANCE;
                }
                ResultKt.throwOnFailure(obj);
                RadinViewModel.this._musicPlanState.setValue(ToolResultState.Loading.INSTANCE);
                String str13 = Intrinsics.areEqual(RadinViewModel.this.getSettings().getValue().getLanguage(), "fa") ? "Persian (Farsi)" : "English";
                String str14 = "You are RADIN BOT's master music composer and producer. Output clean structured Markdown in " + str13 + ".";
                String str15 = this.$prompt;
                String str16 = this.$genre;
                String str17 = this.$mood;
                int i2 = this.$durationSeconds;
                boolean z = this.$instrumentalOnly;
                String strTrimIndent = StringsKt.trimIndent("\n                    Compose a complete music production blueprint for:\n                    Concept: " + str15 + "\n                    Genre: " + str16 + "\n                    Mood: " + str17 + "\n                    Duration: " + i2 + "s\n                    Instrumental Only: " + z + "\n\n                    Include:\n                    1. Track Title, Key, BPM & Energy Curve\n                    2. Instrumentation & Sound Design Palette\n                    3. Section-by-Section Arrangement (Intro, Verse, Chorus, Bridge, Outro) with chord progressions\n                    " + (!z ? "4. Full expressive lyrics matching the mood" : "4. Melodic motif & layering instructions") + "\n                    5. Polished prompt ready for an AI audio renderer\n                ");
                this.L$0 = SpillingKt.nullOutSpilledVariable(str13);
                this.L$1 = SpillingKt.nullOutSpilledVariable(str14);
                this.L$2 = SpillingKt.nullOutSpilledVariable(strTrimIndent);
                this.label = 1;
                objGenerateSingleText$default = GeminiEngine.generateSingleText$default(RadinViewModel.this.getGemini(), strTrimIndent, str14, SpeedMode.SMART, null, this, 8, null);
                if (objGenerateSingleText$default != coroutine_suspended) {
                    str = str13;
                    str2 = strTrimIndent;
                    str3 = str14;
                }
                return coroutine_suspended;
                str4 = (String) objGenerateSingleText$default;
                this.L$0 = SpillingKt.nullOutSpilledVariable(str);
                this.L$1 = SpillingKt.nullOutSpilledVariable(str3);
                this.L$2 = SpillingKt.nullOutSpilledVariable(str2);
                this.L$3 = str4;
                this.label = 2;
                objSaveTextToLibrary = MediaStorageHelper.INSTANCE.saveTextToLibrary(RadinViewModel.this.appContext, str4, "radin_music_plan", "md", this);
                if (objSaveTextToLibrary != coroutine_suspended) {
                    str5 = str;
                    File file2 = (File) objSaveTextToLibrary;
                    String string2 = UUID.randomUUID().toString();
                    Intrinsics.checkNotNullExpressionValue(string2, "toString(...)");
                    String str18 = "mus_" + StringsKt.take(string2, 12);
                    libraryDao = RadinViewModel.this.libraryDao;
                    libraryItemEntity = new LibraryItemEntity(str18, RadinViewModel.this.userId, LibraryItemType.MUSIC_PLAN.getId(), StringsKt.take(this.$prompt, 48), this.$genre + " • " + this.$mood + " • " + this.$durationSeconds + "s", file2.getAbsolutePath(), "text/markdown", 0L, 128, null);
                    str6 = str18;
                    this.L$0 = SpillingKt.nullOutSpilledVariable(str5);
                    this.L$1 = SpillingKt.nullOutSpilledVariable(str3);
                    this.L$2 = SpillingKt.nullOutSpilledVariable(str2);
                    this.L$3 = str4;
                    this.L$4 = SpillingKt.nullOutSpilledVariable(file2);
                    this.L$5 = str6;
                    this.label = 3;
                    if (libraryDao.upsert(libraryItemEntity, this) != coroutine_suspended) {
                        str7 = str4;
                        RadinViewModel.this._musicPlanState.setValue(new ToolResultState.TextSuccess(str7, str6));
                        return Unit.INSTANCE;
                    }
                }
                return coroutine_suspended;
            } catch (CancellationException e) {
                throw e;
            } catch (Exception e2) {
                MutableStateFlow mutableStateFlow = RadinViewModel.this._musicPlanState;
                String localizedMessage = e2.getLocalizedMessage();
                if (localizedMessage == null) {
                    localizedMessage = "Music composition failed.";
                }
                mutableStateFlow.setValue(new ToolResultState.Error(localizedMessage));
            }
        }
    }

    public final void generateMusicPlan(String prompt, String genre, String mood, int durationSeconds, boolean instrumentalOnly) {
        Intrinsics.checkNotNullParameter(prompt, "prompt");
        Intrinsics.checkNotNullParameter(genre, "genre");
        Intrinsics.checkNotNullParameter(mood, "mood");
        if (StringsKt.isBlank(prompt)) {
            return;
        }
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new C05271(prompt, genre, mood, durationSeconds, instrumentalOnly, null), 3, null);
    }

    /* JADX INFO: renamed from: com.example.viewmodel.RadinViewModel$analyzeImage$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: RadinViewModel.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 4, 0}, xi = 1328)
    @DebugMetadata(c = "com.example.viewmodel.RadinViewModel$analyzeImage$1", f = "RadinViewModel.kt", i = {0, 0, 0, 1, 1, 1, 1}, l = {914, 915}, m = "invokeSuspend", n = {"lang", NotificationCompat.CATEGORY_SYSTEM, "q", "lang", NotificationCompat.CATEGORY_SYSTEM, "q", ContentType.Text.TYPE}, nl = {915, 916}, s = {"L$0", "L$1", "L$2", "L$0", "L$1", "L$2", "L$3"}, v = 2)
    static final class C05131 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ Bitmap $bitmap;
        final /* synthetic */ String $question;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C05131(String str, Bitmap bitmap, Continuation<? super C05131> continuation) {
            super(2, continuation);
            this.$question = str;
            this.$bitmap = bitmap;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return RadinViewModel.this.new C05131(this.$question, this.$bitmap, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C05131) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            String str;
            String str2;
            String str3;
            String str4;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            try {
                if (i != 0) {
                    if (i == 1) {
                        str2 = (String) this.L$2;
                        str3 = (String) this.L$1;
                        str = (String) this.L$0;
                        ResultKt.throwOnFailure(obj);
                    } else {
                        if (i != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        str4 = (String) this.L$3;
                        ResultKt.throwOnFailure(obj);
                    }
                    RadinViewModel.this._visionState.setValue(new ToolResultState.TextSuccess(str4, null, 2, null));
                    return Unit.INSTANCE;
                }
                ResultKt.throwOnFailure(obj);
                RadinViewModel.this._visionState.setValue(ToolResultState.Loading.INSTANCE);
                str = Intrinsics.areEqual(RadinViewModel.this.getSettings().getValue().getLanguage(), "fa") ? "Persian (Farsi)" : "English";
                String str5 = "You are RADIN BOT Image Vision expert. Analyze objects, OCR text, charts, UI screenshots, and visual details thoroughly in " + str + " using clean Markdown.";
                String str6 = this.$question;
                RadinViewModel radinViewModel = RadinViewModel.this;
                if (StringsKt.isBlank(str6)) {
                    if (Intrinsics.areEqual(radinViewModel.getSettings().getValue().getLanguage(), "fa")) {
                        str6 = "محتوای این تصویر را کامل توضیح بده، اشیا و متن\u200cهای داخل آن را استخراج کن.";
                    } else {
                        str6 = "Describe this image in detail, identify key objects, and extract any visible text or chart insights.";
                    }
                }
                String str7 = str6;
                this.L$0 = SpillingKt.nullOutSpilledVariable(str);
                this.L$1 = SpillingKt.nullOutSpilledVariable(str5);
                this.L$2 = SpillingKt.nullOutSpilledVariable(str7);
                this.label = 1;
                obj = RadinViewModel.this.getGemini().generateSingleText(str7, str5, SpeedMode.SMART, this.$bitmap, this);
                if (obj != coroutine_suspended) {
                    str2 = str7;
                    str3 = str5;
                }
                return coroutine_suspended;
                String str8 = (String) obj;
                this.L$0 = SpillingKt.nullOutSpilledVariable(str);
                this.L$1 = SpillingKt.nullOutSpilledVariable(str3);
                this.L$2 = SpillingKt.nullOutSpilledVariable(str2);
                this.L$3 = str8;
                this.label = 2;
                if (RadinViewModel.this.getSettingsPrefs().incrementVisionUsage(this) != coroutine_suspended) {
                    str4 = str8;
                    RadinViewModel.this._visionState.setValue(new ToolResultState.TextSuccess(str4, null, 2, null));
                    return Unit.INSTANCE;
                }
                return coroutine_suspended;
            } catch (CancellationException e) {
                throw e;
            } catch (Exception e2) {
                MutableStateFlow mutableStateFlow = RadinViewModel.this._visionState;
                String localizedMessage = e2.getLocalizedMessage();
                if (localizedMessage == null) {
                    localizedMessage = "Image analysis failed.";
                }
                mutableStateFlow.setValue(new ToolResultState.Error(localizedMessage));
            }
        }
    }

    public final void analyzeImage(Bitmap bitmap, String question) {
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        Intrinsics.checkNotNullParameter(question, "question");
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new C05131(question, bitmap, null), 3, null);
    }

    /* JADX INFO: renamed from: com.example.viewmodel.RadinViewModel$runAiSuperRestore$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: RadinViewModel.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 4, 0}, xi = 1328)
    @DebugMetadata(c = "com.example.viewmodel.RadinViewModel$runAiSuperRestore$1", f = "RadinViewModel.kt", i = {1, 2, 2, 2}, l = {930, 937, 939}, m = "invokeSuspend", n = {"enhanced", "enhanced", "file", "id"}, nl = {937, 938, 950}, s = {"L$0", "L$0", "L$1", "L$2"}, v = 2)
    static final class C05371 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ Bitmap $source;
        Object L$0;
        Object L$1;
        Object L$2;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C05371(Bitmap bitmap, Continuation<? super C05371> continuation) {
            super(2, continuation);
            this.$source = bitmap;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return RadinViewModel.this.new C05371(this.$source, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C05371) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code duplicated, block: B:28:0x0105  */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objGenerateImage;
            Bitmap bitmap;
            Object objSaveBitmapToLibrary;
            File file;
            String str;
            LibraryDao libraryDao;
            String str2;
            String id;
            int width;
            int height;
            File file2;
            String str3;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            try {
                if (i != 0) {
                    if (i == 1) {
                        ResultKt.throwOnFailure(obj);
                        objGenerateImage = obj;
                    } else {
                        if (i == 2) {
                            bitmap = (Bitmap) this.L$0;
                            ResultKt.throwOnFailure(obj);
                            objSaveBitmapToLibrary = obj;
                            file = (File) objSaveBitmapToLibrary;
                            String string = UUID.randomUUID().toString();
                            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                            str = "enh_" + StringsKt.take(string, 12);
                            libraryDao = RadinViewModel.this.libraryDao;
                            str2 = RadinViewModel.this.userId;
                            id = LibraryItemType.ENHANCED.getId();
                            width = bitmap.getWidth();
                            height = bitmap.getHeight();
                            this.L$0 = bitmap;
                            this.L$1 = file;
                            this.L$2 = str;
                            this.label = 3;
                            if (libraryDao.upsert(new LibraryItemEntity(str, str2, id, "AI Super-Restore", width + "x" + height + " • Gemini Image", file.getAbsolutePath(), "image/png", 0L, 128, null), this) != coroutine_suspended) {
                                file2 = file;
                                str3 = str;
                            }
                            return coroutine_suspended;
                        }
                        if (i != 3) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        str3 = (String) this.L$2;
                        file2 = (File) this.L$1;
                        bitmap = (Bitmap) this.L$0;
                        ResultKt.throwOnFailure(obj);
                    }
                    MutableStateFlow mutableStateFlow = RadinViewModel.this._enhanceState;
                    String absolutePath = file2.getAbsolutePath();
                    Intrinsics.checkNotNullExpressionValue(absolutePath, "getAbsolutePath(...)");
                    mutableStateFlow.setValue(new ToolResultState.ImageSuccess(bitmap, absolutePath, str3));
                    return Unit.INSTANCE;
                }
                ResultKt.throwOnFailure(obj);
                RadinViewModel.this._enhanceState.setValue(ToolResultState.Loading.INSTANCE);
                this.label = 1;
                objGenerateImage = RadinViewModel.this.getGemini().generateImage("Restore and enhance this exact photograph: dramatically improve sharpness, natural lighting, dynamic range, noise reduction, and fine detail while keeping subjects and composition completely faithful.", ImageModelOption.NANO_BANANA, ImageAspectOption.SQUARE, ImageSizeOption.SIZE_2K, this.$source, this);
                if (objGenerateImage == coroutine_suspended) {
                }
                return coroutine_suspended;
                bitmap = (Bitmap) objGenerateImage;
                this.L$0 = bitmap;
                this.label = 2;
                objSaveBitmapToLibrary = MediaStorageHelper.INSTANCE.saveBitmapToLibrary(RadinViewModel.this.appContext, bitmap, "radin_enhanced", this);
                if (objSaveBitmapToLibrary != coroutine_suspended) {
                    file = (File) objSaveBitmapToLibrary;
                    String string2 = UUID.randomUUID().toString();
                    Intrinsics.checkNotNullExpressionValue(string2, "toString(...)");
                    str = "enh_" + StringsKt.take(string2, 12);
                    libraryDao = RadinViewModel.this.libraryDao;
                    str2 = RadinViewModel.this.userId;
                    id = LibraryItemType.ENHANCED.getId();
                    width = bitmap.getWidth();
                    height = bitmap.getHeight();
                    this.L$0 = bitmap;
                    this.L$1 = file;
                    this.L$2 = str;
                    this.label = 3;
                    if (libraryDao.upsert(new LibraryItemEntity(str, str2, id, "AI Super-Restore", width + "x" + height + " • Gemini Image", file.getAbsolutePath(), "image/png", 0L, 128, null), this) != coroutine_suspended) {
                        file2 = file;
                        str3 = str;
                        MutableStateFlow mutableStateFlow2 = RadinViewModel.this._enhanceState;
                        String absolutePath2 = file2.getAbsolutePath();
                        Intrinsics.checkNotNullExpressionValue(absolutePath2, "getAbsolutePath(...)");
                        mutableStateFlow2.setValue(new ToolResultState.ImageSuccess(bitmap, absolutePath2, str3));
                        return Unit.INSTANCE;
                    }
                }
                return coroutine_suspended;
            } catch (CancellationException e) {
                throw e;
            } catch (Exception e2) {
                MutableStateFlow mutableStateFlow3 = RadinViewModel.this._enhanceState;
                String localizedMessage = e2.getLocalizedMessage();
                if (localizedMessage == null) {
                    localizedMessage = "AI enhancement failed.";
                }
                mutableStateFlow3.setValue(new ToolResultState.Error(localizedMessage));
            }
        }
    }

    public final void runAiSuperRestore(Bitmap source) {
        Intrinsics.checkNotNullParameter(source, "source");
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new C05371(source, null), 3, null);
    }

    /* JADX INFO: renamed from: com.example.viewmodel.RadinViewModel$saveEnhancedToLibrary$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: RadinViewModel.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 4, 0}, xi = 1328)
    @DebugMetadata(c = "com.example.viewmodel.RadinViewModel$saveEnhancedToLibrary$1", f = "RadinViewModel.kt", i = {1, 2}, l = {961, 962, 973}, m = "invokeSuspend", n = {"file", "file"}, nl = {962, 973, 974}, s = {"L$0", "L$0"}, v = 2)
    static final class C05401 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ Bitmap $bitmap;
        final /* synthetic */ String $label;
        Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C05401(Bitmap bitmap, String str, Continuation<? super C05401> continuation) {
            super(2, continuation);
            this.$bitmap = bitmap;
            this.$label = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return RadinViewModel.this.new C05401(this.$bitmap, this.$label, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C05401) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code restructure failed: missing block: B:19:0x0106, code lost:
        
            if (r4.m8905saveBitmapToGalleryBWLJW6A(r5, r6, "RADIN_" + r7, r18) == r1) goto L20;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r19) {
            /*
                Method dump skipped, instruction units count: 300
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.example.viewmodel.RadinViewModel.C05401.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    public final void saveEnhancedToLibrary(Bitmap bitmap, String label) {
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        Intrinsics.checkNotNullParameter(label, "label");
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new C05401(bitmap, label, null), 3, null);
    }

    /* JADX INFO: renamed from: com.example.viewmodel.RadinViewModel$recordAudioExportToLibrary$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: RadinViewModel.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 4, 0}, xi = 1328)
    @DebugMetadata(c = "com.example.viewmodel.RadinViewModel$recordAudioExportToLibrary$1", f = "RadinViewModel.kt", i = {}, l = {980, 991}, m = "invokeSuspend", n = {}, nl = {991, 992}, s = {}, v = 2)
    static final class C05321 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ File $file;
        final /* synthetic */ String $textPreview;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C05321(String str, File file, Continuation<? super C05321> continuation) {
            super(2, continuation);
            this.$textPreview = str;
            this.$file = file;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return RadinViewModel.this.new C05321(this.$textPreview, this.$file, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C05321) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code restructure failed: missing block: B:17:0x00c0, code lost:
        
            if (r18.this$0.getSettingsPrefs().incrementAudioUsage(r18) == r1) goto L18;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r19) {
            /*
                Method dump skipped, instruction units count: 241
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.example.viewmodel.RadinViewModel.C05321.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    public final void recordAudioExportToLibrary(File file, String textPreview) {
        Intrinsics.checkNotNullParameter(file, "file");
        Intrinsics.checkNotNullParameter(textPreview, "textPreview");
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new C05321(textPreview, file, null), 3, null);
    }

    /* JADX INFO: renamed from: com.example.viewmodel.RadinViewModel$runWebResearch$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: RadinViewModel.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 4, 0}, xi = 1328)
    @DebugMetadata(c = "com.example.viewmodel.RadinViewModel$runWebResearch$1", f = "RadinViewModel.kt", i = {0, 0}, l = {PointerIconCompat.TYPE_ALL_SCROLL}, m = "invokeSuspend", n = {"lang", NotificationCompat.CATEGORY_SYSTEM}, nl = {PointerIconCompat.TYPE_HORIZONTAL_DOUBLE_ARROW}, s = {"L$0", "L$1"}, v = 2)
    static final class C05381 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $query;
        Object L$0;
        Object L$1;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C05381(String str, Continuation<? super C05381> continuation) {
            super(2, continuation);
            this.$query = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return RadinViewModel.this.new C05381(this.$query, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C05381) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            try {
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    RadinViewModel.this._webSearchState.setValue(ToolResultState.Loading.INSTANCE);
                    String str = Intrinsics.areEqual(RadinViewModel.this.getSettings().getValue().getLanguage(), "fa") ? "Persian (Farsi)" : "English";
                    String strTrimIndent = StringsKt.trimIndent("\n                    You are RADIN BOT Web Research Analyst. Answer in " + str + " with crisp structured Markdown:\n                    - Executive Summary\n                    - Key Facts & Data Points\n                    - Related angles & verified context to double-check\n                    Be transparent about knowledge limitations whenever live real-time crawling is unavailable inside the current SDK tier.\n                ");
                    this.L$0 = SpillingKt.nullOutSpilledVariable(str);
                    this.L$1 = SpillingKt.nullOutSpilledVariable(strTrimIndent);
                    this.label = 1;
                    obj = GeminiEngine.generateSingleText$default(RadinViewModel.this.getGemini(), this.$query, strTrimIndent, SpeedMode.SMART, null, this, 8, null);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                RadinViewModel.this._webSearchState.setValue(new ToolResultState.TextSuccess((String) obj, null, 2, null));
            } catch (CancellationException e) {
                throw e;
            } catch (Exception e2) {
                MutableStateFlow mutableStateFlow = RadinViewModel.this._webSearchState;
                String localizedMessage = e2.getLocalizedMessage();
                if (localizedMessage == null) {
                    localizedMessage = "Research query failed.";
                }
                mutableStateFlow.setValue(new ToolResultState.Error(localizedMessage));
            }
            return Unit.INSTANCE;
        }
    }

    public final void runWebResearch(String query) {
        Intrinsics.checkNotNullParameter(query, "query");
        if (StringsKt.isBlank(query)) {
            return;
        }
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new C05381(query, null), 3, null);
    }

    public static /* synthetic */ void createOrUpdateProject$default(RadinViewModel radinViewModel, String str, String str2, String str3, int i, Object obj) {
        if ((i & 4) != 0) {
            str3 = null;
        }
        radinViewModel.createOrUpdateProject(str, str2, str3);
    }

    public final void createOrUpdateProject(String name, String description, String existingId) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(description, "description");
        String strTake = StringsKt.take(StringsKt.trim((CharSequence) name).toString(), 100);
        if (StringsKt.isBlank(strTake)) {
            return;
        }
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new C05201(existingId, this, strTake, description, null), 3, null);
    }

    /* JADX INFO: renamed from: com.example.viewmodel.RadinViewModel$createOrUpdateProject$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: RadinViewModel.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 4, 0}, xi = 1328)
    @DebugMetadata(c = "com.example.viewmodel.RadinViewModel$createOrUpdateProject$1", f = "RadinViewModel.kt", i = {0, 0, 0, 1, 1, 1}, l = {1038, 1040}, m = "invokeSuspend", n = {"id", "entity", "now", "id", "entity", "now"}, nl = {1039, 1042}, s = {"L$0", "L$1", "J$0", "L$0", "L$1", "J$0"}, v = 2)
    static final class C05201 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $clean;
        final /* synthetic */ String $description;
        final /* synthetic */ String $existingId;
        long J$0;
        Object L$0;
        Object L$1;
        int label;
        final /* synthetic */ RadinViewModel this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C05201(String str, RadinViewModel radinViewModel, String str2, String str3, Continuation<? super C05201> continuation) {
            super(2, continuation);
            this.$existingId = str;
            this.this$0 = radinViewModel;
            this.$clean = str2;
            this.$description = str3;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C05201(this.$existingId, this.this$0, this.$clean, this.$description, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C05201) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code restructure failed: missing block: B:20:0x00df, code lost:
        
            if (r13.this$0.cloudRepo.m8655upsertProjectBWLJW6A(r5, r13.$clean, r1.getDescription(), r13) == r0) goto L21;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r14) {
            /*
                Method dump skipped, instruction units count: 229
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.example.viewmodel.RadinViewModel.C05201.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX INFO: renamed from: com.example.viewmodel.RadinViewModel$deleteProject$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: RadinViewModel.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 4, 0}, xi = 1328)
    @DebugMetadata(c = "com.example.viewmodel.RadinViewModel$deleteProject$1", f = "RadinViewModel.kt", i = {}, l = {1047, 1049}, m = "invokeSuspend", n = {}, nl = {1048, ClientProto.METHOD_SIGNATURE_FIELD_NUMBER}, s = {}, v = 2)
    static final class C05251 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $projectId;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C05251(String str, Continuation<? super C05251> continuation) {
            super(2, continuation);
            this.$projectId = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return RadinViewModel.this.new C05251(this.$projectId, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C05251) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code restructure failed: missing block: B:16:0x005d, code lost:
        
            if (r5.this$0.cloudRepo.m8650deleteProjectgIAlus(r5.$projectId, r5) == r0) goto L17;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r6) {
            /*
                r5 = this;
                java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r1 = r5.label
                r2 = 2
                r3 = 1
                if (r1 == 0) goto L23
                if (r1 == r3) goto L1f
                if (r1 != r2) goto L17
                kotlin.ResultKt.throwOnFailure(r6)
                kotlin.Result r6 = (kotlin.Result) r6
                r6.getValue()
                goto L60
            L17:
                java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
                java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
                r5.<init>(r6)
                throw r5
            L1f:
                kotlin.ResultKt.throwOnFailure(r6)
                goto L3a
            L23:
                kotlin.ResultKt.throwOnFailure(r6)
                com.example.viewmodel.RadinViewModel r6 = com.example.viewmodel.RadinViewModel.this
                com.example.data.local.ProjectDao r6 = com.example.viewmodel.RadinViewModel.access$getProjectDao$p(r6)
                java.lang.String r1 = r5.$projectId
                r4 = r5
                kotlin.coroutines.Continuation r4 = (kotlin.coroutines.Continuation) r4
                r5.label = r3
                java.lang.Object r6 = r6.deleteById(r1, r4)
                if (r6 != r0) goto L3a
                goto L5f
            L3a:
                com.example.viewmodel.RadinViewModel r6 = com.example.viewmodel.RadinViewModel.this
                kotlinx.coroutines.flow.StateFlow r6 = r6.getSettings()
                java.lang.Object r6 = r6.getValue()
                com.example.data.local.RadinSettings r6 = (com.example.data.local.RadinSettings) r6
                boolean r6 = r6.getCloudSyncEnabled()
                if (r6 == 0) goto L60
                com.example.viewmodel.RadinViewModel r6 = com.example.viewmodel.RadinViewModel.this
                com.example.data.remote.RadinCloudRepository r6 = com.example.viewmodel.RadinViewModel.access$getCloudRepo$p(r6)
                java.lang.String r1 = r5.$projectId
                r3 = r5
                kotlin.coroutines.Continuation r3 = (kotlin.coroutines.Continuation) r3
                r5.label = r2
                java.lang.Object r5 = r6.m8650deleteProjectgIAlus(r1, r3)
                if (r5 != r0) goto L60
            L5f:
                return r0
            L60:
                kotlin.Unit r5 = kotlin.Unit.INSTANCE
                return r5
            */
            throw new UnsupportedOperationException("Method not decompiled: com.example.viewmodel.RadinViewModel.C05251.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    public final void deleteProject(String projectId) {
        Intrinsics.checkNotNullParameter(projectId, "projectId");
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new C05251(projectId, null), 3, null);
    }

    public final void addMemory(String content) {
        Intrinsics.checkNotNullParameter(content, "content");
        String strTake = StringsKt.take(StringsKt.trim((CharSequence) content).toString(), 500);
        if (StringsKt.isBlank(strTake)) {
            return;
        }
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new AnonymousClass1(strTake, null), 3, null);
    }

    /* JADX INFO: renamed from: com.example.viewmodel.RadinViewModel$addMemory$1, reason: invalid class name */
    /* JADX INFO: compiled from: RadinViewModel.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 4, 0}, xi = 1328)
    @DebugMetadata(c = "com.example.viewmodel.RadinViewModel$addMemory$1", f = "RadinViewModel.kt", i = {0, 1}, l = {1060, 1062}, m = "invokeSuspend", n = {"id", "id"}, nl = {1061, 1064}, s = {"L$0", "L$0"}, v = 2)
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $clean;
        Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(String str, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$clean = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return RadinViewModel.this.new AnonymousClass1(this.$clean, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code restructure failed: missing block: B:17:0x00ac, code lost:
        
            if (r12.this$0.cloudRepo.m8647addMemory0E7RQCE(r1, r12.$clean, r12) == r0) goto L18;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r13) {
            /*
                r12 = this;
                java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r1 = r12.label
                r2 = 2
                r3 = 1
                if (r1 == 0) goto L2c
                if (r1 == r3) goto L24
                if (r1 != r2) goto L1c
                java.lang.Object r12 = r12.L$0
                java.lang.String r12 = (java.lang.String) r12
                kotlin.ResultKt.throwOnFailure(r13)
                kotlin.Result r13 = (kotlin.Result) r13
                r13.getValue()
                goto Laf
            L1c:
                java.lang.IllegalStateException r12 = new java.lang.IllegalStateException
                java.lang.String r13 = "call to 'resume' before 'invoke' with coroutine"
                r12.<init>(r13)
                throw r12
            L24:
                java.lang.Object r1 = r12.L$0
                java.lang.String r1 = (java.lang.String) r1
                kotlin.ResultKt.throwOnFailure(r13)
                goto L83
            L2c:
                kotlin.ResultKt.throwOnFailure(r13)
                java.util.UUID r13 = java.util.UUID.randomUUID()
                java.lang.String r4 = r13.toString()
                java.lang.String r13 = "toString(...)"
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r4, r13)
                r8 = 4
                r9 = 0
                java.lang.String r5 = "-"
                java.lang.String r6 = ""
                r7 = 0
                java.lang.String r13 = kotlin.text.StringsKt.replace$default(r4, r5, r6, r7, r8, r9)
                r1 = 12
                java.lang.String r13 = kotlin.text.StringsKt.take(r13, r1)
                java.lang.StringBuilder r1 = new java.lang.StringBuilder
                java.lang.String r4 = "mem_"
                r1.<init>(r4)
                java.lang.StringBuilder r13 = r1.append(r13)
                java.lang.String r5 = r13.toString()
                com.example.viewmodel.RadinViewModel r13 = com.example.viewmodel.RadinViewModel.this
                com.example.data.local.MemoryDao r13 = com.example.viewmodel.RadinViewModel.access$getMemoryDao$p(r13)
                com.example.data.local.MemoryEntity r4 = new com.example.data.local.MemoryEntity
                com.example.viewmodel.RadinViewModel r1 = com.example.viewmodel.RadinViewModel.this
                java.lang.String r6 = com.example.viewmodel.RadinViewModel.access$getUserId$p(r1)
                java.lang.String r7 = r12.$clean
                r10 = 8
                r11 = 0
                r8 = 0
                r4.<init>(r5, r6, r7, r8, r10, r11)
                r1 = r12
                kotlin.coroutines.Continuation r1 = (kotlin.coroutines.Continuation) r1
                r12.L$0 = r5
                r12.label = r3
                java.lang.Object r13 = r13.upsert(r4, r1)
                if (r13 != r0) goto L82
                goto Lae
            L82:
                r1 = r5
            L83:
                com.example.viewmodel.RadinViewModel r13 = com.example.viewmodel.RadinViewModel.this
                kotlinx.coroutines.flow.StateFlow r13 = r13.getSettings()
                java.lang.Object r13 = r13.getValue()
                com.example.data.local.RadinSettings r13 = (com.example.data.local.RadinSettings) r13
                boolean r13 = r13.getCloudSyncEnabled()
                if (r13 == 0) goto Laf
                com.example.viewmodel.RadinViewModel r13 = com.example.viewmodel.RadinViewModel.this
                com.example.data.remote.RadinCloudRepository r13 = com.example.viewmodel.RadinViewModel.access$getCloudRepo$p(r13)
                java.lang.String r3 = r12.$clean
                r4 = r12
                kotlin.coroutines.Continuation r4 = (kotlin.coroutines.Continuation) r4
                java.lang.Object r5 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r1)
                r12.L$0 = r5
                r12.label = r2
                java.lang.Object r12 = r13.m8647addMemory0E7RQCE(r1, r3, r4)
                if (r12 != r0) goto Laf
            Lae:
                return r0
            Laf:
                kotlin.Unit r12 = kotlin.Unit.INSTANCE
                return r12
            */
            throw new UnsupportedOperationException("Method not decompiled: com.example.viewmodel.RadinViewModel.AnonymousClass1.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX INFO: renamed from: com.example.viewmodel.RadinViewModel$deleteMemory$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: RadinViewModel.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 4, 0}, xi = 1328)
    @DebugMetadata(c = "com.example.viewmodel.RadinViewModel$deleteMemory$1", f = "RadinViewModel.kt", i = {}, l = {1069, 1071}, m = "invokeSuspend", n = {}, nl = {1070, 1073}, s = {}, v = 2)
    static final class C05241 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $memoryId;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C05241(String str, Continuation<? super C05241> continuation) {
            super(2, continuation);
            this.$memoryId = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return RadinViewModel.this.new C05241(this.$memoryId, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C05241) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code restructure failed: missing block: B:16:0x005d, code lost:
        
            if (r5.this$0.cloudRepo.m8649deleteMemorygIAlus(r5.$memoryId, r5) == r0) goto L17;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r6) {
            /*
                r5 = this;
                java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r1 = r5.label
                r2 = 2
                r3 = 1
                if (r1 == 0) goto L23
                if (r1 == r3) goto L1f
                if (r1 != r2) goto L17
                kotlin.ResultKt.throwOnFailure(r6)
                kotlin.Result r6 = (kotlin.Result) r6
                r6.getValue()
                goto L60
            L17:
                java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
                java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
                r5.<init>(r6)
                throw r5
            L1f:
                kotlin.ResultKt.throwOnFailure(r6)
                goto L3a
            L23:
                kotlin.ResultKt.throwOnFailure(r6)
                com.example.viewmodel.RadinViewModel r6 = com.example.viewmodel.RadinViewModel.this
                com.example.data.local.MemoryDao r6 = com.example.viewmodel.RadinViewModel.access$getMemoryDao$p(r6)
                java.lang.String r1 = r5.$memoryId
                r4 = r5
                kotlin.coroutines.Continuation r4 = (kotlin.coroutines.Continuation) r4
                r5.label = r3
                java.lang.Object r6 = r6.deleteById(r1, r4)
                if (r6 != r0) goto L3a
                goto L5f
            L3a:
                com.example.viewmodel.RadinViewModel r6 = com.example.viewmodel.RadinViewModel.this
                kotlinx.coroutines.flow.StateFlow r6 = r6.getSettings()
                java.lang.Object r6 = r6.getValue()
                com.example.data.local.RadinSettings r6 = (com.example.data.local.RadinSettings) r6
                boolean r6 = r6.getCloudSyncEnabled()
                if (r6 == 0) goto L60
                com.example.viewmodel.RadinViewModel r6 = com.example.viewmodel.RadinViewModel.this
                com.example.data.remote.RadinCloudRepository r6 = com.example.viewmodel.RadinViewModel.access$getCloudRepo$p(r6)
                java.lang.String r1 = r5.$memoryId
                r3 = r5
                kotlin.coroutines.Continuation r3 = (kotlin.coroutines.Continuation) r3
                r5.label = r2
                java.lang.Object r5 = r6.m8649deleteMemorygIAlus(r1, r3)
                if (r5 != r0) goto L60
            L5f:
                return r0
            L60:
                kotlin.Unit r5 = kotlin.Unit.INSTANCE
                return r5
            */
            throw new UnsupportedOperationException("Method not decompiled: com.example.viewmodel.RadinViewModel.C05241.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    public final void deleteMemory(String memoryId) {
        Intrinsics.checkNotNullParameter(memoryId, "memoryId");
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new C05241(memoryId, null), 3, null);
    }

    /* JADX INFO: renamed from: com.example.viewmodel.RadinViewModel$deleteLibraryItem$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: RadinViewModel.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 4, 0}, xi = 1328)
    @DebugMetadata(c = "com.example.viewmodel.RadinViewModel$deleteLibraryItem$1", f = "RadinViewModel.kt", i = {0}, l = {1079}, m = "invokeSuspend", n = {"$this$launch"}, nl = {1080}, s = {"L$0"}, v = 2)
    static final class C05231 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ LibraryItemEntity $item;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C05231(LibraryItemEntity libraryItemEntity, Continuation<? super C05231> continuation) {
            super(2, continuation);
            this.$item = libraryItemEntity;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C05231 c05231 = RadinViewModel.this.new C05231(this.$item, continuation);
            c05231.L$0 = obj;
            return c05231;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C05231) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                this.L$0 = coroutineScope;
                this.label = 1;
                if (RadinViewModel.this.libraryDao.deleteById(this.$item.getId(), this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            String filePath = this.$item.getFilePath();
            if (filePath != null) {
                String absolutePath = RadinViewModel.this.appContext.getFilesDir().getAbsolutePath();
                Intrinsics.checkNotNullExpressionValue(absolutePath, "getAbsolutePath(...)");
                if (StringsKt.startsWith$default(filePath, absolutePath, false, 2, (Object) null)) {
                    try {
                        Result.Companion companion = Result.INSTANCE;
                        Result.m9345constructorimpl(Boxing.boxBoolean(new File(filePath).delete()));
                    } catch (Throwable th) {
                        Result.Companion companion2 = Result.INSTANCE;
                        Result.m9345constructorimpl(ResultKt.createFailure(th));
                    }
                }
            }
            return Unit.INSTANCE;
        }
    }

    public final void deleteLibraryItem(LibraryItemEntity item) {
        Intrinsics.checkNotNullParameter(item, "item");
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new C05231(item, null), 3, null);
    }

    /* JADX INFO: renamed from: com.example.viewmodel.RadinViewModel$clearAllHistory$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: RadinViewModel.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 4, 0}, xi = 1328)
    @DebugMetadata(c = "com.example.viewmodel.RadinViewModel$clearAllHistory$1", f = "RadinViewModel.kt", i = {}, l = {1091, 1092}, m = "invokeSuspend", n = {}, nl = {1092, 1093}, s = {}, v = 2)
    static final class C05181 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        C05181(Continuation<? super C05181> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return RadinViewModel.this.new C05181(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C05181) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code restructure failed: missing block: B:14:0x004e, code lost:
        
            if (r5.this$0.conversationDao.deleteAllForUser(r5.this$0.userId, r5) == r0) goto L15;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r6) {
            /*
                r5 = this;
                java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r1 = r5.label
                r2 = 2
                r3 = 1
                if (r1 == 0) goto L1e
                if (r1 == r3) goto L1a
                if (r1 != r2) goto L12
                kotlin.ResultKt.throwOnFailure(r6)
                goto L51
            L12:
                java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
                java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
                r5.<init>(r6)
                throw r5
            L1a:
                kotlin.ResultKt.throwOnFailure(r6)
                goto L39
            L1e:
                kotlin.ResultKt.throwOnFailure(r6)
                com.example.viewmodel.RadinViewModel r6 = com.example.viewmodel.RadinViewModel.this
                com.example.data.local.MessageDao r6 = com.example.viewmodel.RadinViewModel.access$getMessageDao$p(r6)
                com.example.viewmodel.RadinViewModel r1 = com.example.viewmodel.RadinViewModel.this
                java.lang.String r1 = com.example.viewmodel.RadinViewModel.access$getUserId$p(r1)
                r4 = r5
                kotlin.coroutines.Continuation r4 = (kotlin.coroutines.Continuation) r4
                r5.label = r3
                java.lang.Object r6 = r6.deleteAllForUser(r1, r4)
                if (r6 != r0) goto L39
                goto L50
            L39:
                com.example.viewmodel.RadinViewModel r6 = com.example.viewmodel.RadinViewModel.this
                com.example.data.local.ConversationDao r6 = com.example.viewmodel.RadinViewModel.access$getConversationDao$p(r6)
                com.example.viewmodel.RadinViewModel r1 = com.example.viewmodel.RadinViewModel.this
                java.lang.String r1 = com.example.viewmodel.RadinViewModel.access$getUserId$p(r1)
                r3 = r5
                kotlin.coroutines.Continuation r3 = (kotlin.coroutines.Continuation) r3
                r5.label = r2
                java.lang.Object r6 = r6.deleteAllForUser(r1, r3)
                if (r6 != r0) goto L51
            L50:
                return r0
            L51:
                com.example.viewmodel.RadinViewModel r6 = com.example.viewmodel.RadinViewModel.this
                kotlinx.coroutines.flow.MutableStateFlow r6 = com.example.viewmodel.RadinViewModel.access$get_activeConversationId$p(r6)
                r0 = 0
                r6.setValue(r0)
                com.example.viewmodel.RadinViewModel r5 = com.example.viewmodel.RadinViewModel.this
                kotlinx.coroutines.flow.StateFlow r6 = r5.getSettings()
                java.lang.Object r6 = r6.getValue()
                com.example.data.local.RadinSettings r6 = (com.example.data.local.RadinSettings) r6
                java.lang.String r6 = r6.getLanguage()
                java.lang.String r0 = "fa"
                boolean r6 = kotlin.jvm.internal.Intrinsics.areEqual(r6, r0)
                if (r6 == 0) goto L76
                java.lang.String r6 = "تمام تاریخچه گفتگوها پاک شد"
                goto L78
            L76:
                java.lang.String r6 = "All chat history cleared"
            L78:
                r5.showToast(r6)
                kotlin.Unit r5 = kotlin.Unit.INSTANCE
                return r5
            */
            throw new UnsupportedOperationException("Method not decompiled: com.example.viewmodel.RadinViewModel.C05181.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    public final void clearAllHistory() {
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new C05181(null), 3, null);
    }

    /* JADX INFO: renamed from: com.example.viewmodel.RadinViewModel$clearAllLibrary$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: RadinViewModel.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 4, 0}, xi = 1328)
    @DebugMetadata(c = "com.example.viewmodel.RadinViewModel$clearAllLibrary$1", f = "RadinViewModel.kt", i = {}, l = {1100}, m = "invokeSuspend", n = {}, nl = {1101}, s = {}, v = 2)
    static final class C05191 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        C05191(Continuation<? super C05191> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return RadinViewModel.this.new C05191(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C05191) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                this.label = 1;
                if (RadinViewModel.this.libraryDao.deleteAllForUser(RadinViewModel.this.userId, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            RadinViewModel radinViewModel = RadinViewModel.this;
            radinViewModel.showToast(Intrinsics.areEqual(radinViewModel.getSettings().getValue().getLanguage(), "fa") ? "کتابخانه پاک\u200cسازی شد" : "Library cleared");
            return Unit.INSTANCE;
        }
    }

    public final void clearAllLibrary() {
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new C05191(null), 3, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void notifyMediaDone(String title, String body) {
        if (this.settings.getValue().getNotificationsEnabled() && this.settings.getValue().getNotifyMediaComplete()) {
            NotificationHelper.showNotification$default(NotificationHelper.INSTANCE, this.appContext, title, body, 0, 8, null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void notifyIfError(String body) {
        if (this.settings.getValue().getNotificationsEnabled() && this.settings.getValue().getNotifyErrors()) {
            NotificationHelper.showNotification$default(NotificationHelper.INSTANCE, this.appContext, Intrinsics.areEqual(this.settings.getValue().getLanguage(), "fa") ? "خطا در پردازش" : "Processing Error", body, 0, 8, null);
        }
    }

    /* JADX INFO: renamed from: com.example.viewmodel.RadinViewModel$startServerClockTicker$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: RadinViewModel.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 4, 0}, xi = 1328)
    @DebugMetadata(c = "com.example.viewmodel.RadinViewModel$startServerClockTicker$1", f = "RadinViewModel.kt", i = {}, l = {1126}, m = "invokeSuspend", n = {}, nl = {-1}, s = {}, v = 2)
    static final class C05481 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        C05481(Continuation<? super C05481> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return RadinViewModel.this.new C05481(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C05481) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i != 0 && i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            do {
                RadinViewModel.this._serverTickMs.setValue(Boxing.boxLong(System.currentTimeMillis() + ((Number) RadinViewModel.this._serverTimeOffsetMs.getValue()).longValue()));
                this.label = 1;
            } while (DelayKt.delay(1000L, this) != coroutine_suspended);
            return coroutine_suspended;
        }
    }

    private final void startServerClockTicker() {
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new C05481(null), 3, null);
    }

    /* JADX INFO: renamed from: com.example.viewmodel.RadinViewModel$bootstrapSubscriptionAndV2$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: RadinViewModel.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 4, 0}, xi = 1328)
    @DebugMetadata(c = "com.example.viewmodel.RadinViewModel$bootstrapSubscriptionAndV2$1", f = "RadinViewModel.kt", i = {1, 1, 1, 2, 2, 2, 2, 2}, l = {1133, 1141, 1144}, m = "invokeSuspend", n = {"initResult", "sub", "offsetMs", "initResult", "sub", "currentSettings", "code", "offsetMs"}, nl = {1134, 1142, 1145}, s = {"L$0", "L$3", "J$0", "L$0", "L$3", "L$4", "L$5", "J$0"}, v = 2)
    static final class C05161 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        long J$0;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        int label;

        C05161(Continuation<? super C05161> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return RadinViewModel.this.new C05161(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C05161) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code duplicated, block: B:26:0x00ec  */
        /* JADX WARN: Code duplicated, block: B:29:0x0119  */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM8663ensureSubscriptionAndSyncClock0E7RQCE;
            Object obj2;
            RadinViewModel radinViewModel;
            CloudSubscription cloudSubscription;
            long jLongValue;
            Object objFirst;
            Object obj3;
            RadinSettings radinSettings;
            String pendingReferralCode;
            SettingsPreferences settingsPrefs;
            RadinViewModel radinViewModel2;
            String str;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                this.label = 1;
                objM8663ensureSubscriptionAndSyncClock0E7RQCE = RadinViewModel.this.getSubRepo().m8663ensureSubscriptionAndSyncClock0E7RQCE(RadinViewModel.this.userDisplayName, RadinViewModel.this.userEmail, this);
                if (objM8663ensureSubscriptionAndSyncClock0E7RQCE != coroutine_suspended) {
                }
                return coroutine_suspended;
            }
            if (i == 1) {
                ResultKt.throwOnFailure(obj);
                objM8663ensureSubscriptionAndSyncClock0E7RQCE = ((Result) obj).getValue();
            } else {
                if (i == 2) {
                    long j = this.J$0;
                    CloudSubscription cloudSubscription2 = (CloudSubscription) this.L$3;
                    RadinViewModel radinViewModel3 = (RadinViewModel) this.L$2;
                    obj2 = this.L$1;
                    Object obj4 = this.L$0;
                    ResultKt.throwOnFailure(obj);
                    obj3 = obj4;
                    jLongValue = j;
                    cloudSubscription = cloudSubscription2;
                    objFirst = obj;
                    radinViewModel = radinViewModel3;
                    radinSettings = (RadinSettings) objFirst;
                    if (!StringsKt.isBlank(radinSettings.getPendingReferralCode())) {
                        pendingReferralCode = radinSettings.getPendingReferralCode();
                        settingsPrefs = radinViewModel.getSettingsPrefs();
                        this.L$0 = SpillingKt.nullOutSpilledVariable(obj3);
                        this.L$1 = obj2;
                        this.L$2 = radinViewModel;
                        this.L$3 = SpillingKt.nullOutSpilledVariable(cloudSubscription);
                        this.L$4 = SpillingKt.nullOutSpilledVariable(radinSettings);
                        this.L$5 = pendingReferralCode;
                        this.J$0 = jLongValue;
                        this.label = 3;
                        if (settingsPrefs.setPendingReferralCode("", this) != coroutine_suspended) {
                            radinViewModel2 = radinViewModel;
                            str = pendingReferralCode;
                        }
                        return coroutine_suspended;
                    }
                    return Unit.INSTANCE;
                }
                if (i != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                str = (String) this.L$5;
                radinViewModel2 = (RadinViewModel) this.L$2;
                ResultKt.throwOnFailure(obj);
            }
            radinViewModel2.redeemReferralCode(str);
            return Unit.INSTANCE;
            obj2 = objM8663ensureSubscriptionAndSyncClock0E7RQCE;
            radinViewModel = RadinViewModel.this;
            if (Result.m9352isSuccessimpl(obj2)) {
                Pair pair = (Pair) obj2;
                cloudSubscription = (CloudSubscription) pair.component1();
                jLongValue = ((Number) pair.component2()).longValue();
                radinViewModel._subscription.setValue(cloudSubscription);
                radinViewModel._serverTimeOffsetMs.setValue(Boxing.boxLong(jLongValue));
                radinViewModel._serverTickMs.setValue(Boxing.boxLong(System.currentTimeMillis() + jLongValue));
                if (cloudSubscription.isAdmin()) {
                    radinViewModel.startAdminObservers();
                }
                Flow<RadinSettings> settingsFlow = radinViewModel.getSettingsPrefs().getSettingsFlow();
                this.L$0 = SpillingKt.nullOutSpilledVariable(obj2);
                this.L$1 = obj2;
                this.L$2 = radinViewModel;
                this.L$3 = SpillingKt.nullOutSpilledVariable(cloudSubscription);
                this.J$0 = jLongValue;
                this.label = 2;
                objFirst = FlowKt.first(settingsFlow, this);
                if (objFirst != coroutine_suspended) {
                    obj3 = obj2;
                    radinSettings = (RadinSettings) objFirst;
                    if (!StringsKt.isBlank(radinSettings.getPendingReferralCode())) {
                        pendingReferralCode = radinSettings.getPendingReferralCode();
                        settingsPrefs = radinViewModel.getSettingsPrefs();
                        this.L$0 = SpillingKt.nullOutSpilledVariable(obj3);
                        this.L$1 = obj2;
                        this.L$2 = radinViewModel;
                        this.L$3 = SpillingKt.nullOutSpilledVariable(cloudSubscription);
                        this.L$4 = SpillingKt.nullOutSpilledVariable(radinSettings);
                        this.L$5 = pendingReferralCode;
                        this.J$0 = jLongValue;
                        this.label = 3;
                        if (settingsPrefs.setPendingReferralCode("", this) != coroutine_suspended) {
                            radinViewModel2 = radinViewModel;
                            str = pendingReferralCode;
                            radinViewModel2.redeemReferralCode(str);
                        }
                    }
                }
                return coroutine_suspended;
            }
            return Unit.INSTANCE;
        }
    }

    private final void bootstrapSubscriptionAndV2() {
        RadinViewModel radinViewModel = this;
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(radinViewModel), null, null, new C05161(null), 3, null);
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(radinViewModel), null, null, new AnonymousClass2(null), 3, null);
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(radinViewModel), null, null, new AnonymousClass3(null), 3, null);
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(radinViewModel), null, null, new AnonymousClass4(null), 3, null);
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(radinViewModel), null, null, new AnonymousClass5(null), 3, null);
    }

    /* JADX INFO: renamed from: com.example.viewmodel.RadinViewModel$bootstrapSubscriptionAndV2$2, reason: invalid class name */
    /* JADX INFO: compiled from: RadinViewModel.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 4, 0}, xi = 1328)
    @DebugMetadata(c = "com.example.viewmodel.RadinViewModel$bootstrapSubscriptionAndV2$2", f = "RadinViewModel.kt", i = {}, l = {1158}, m = "invokeSuspend", n = {}, nl = {1162}, s = {}, v = 2)
    static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        AnonymousClass2(Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return RadinViewModel.this.new AnonymousClass2(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                Flow flowM10944catch = FlowKt.m10944catch(RadinViewModel.this.getSubRepo().observeOwnSubscription(), new AnonymousClass1(null));
                final RadinViewModel radinViewModel = RadinViewModel.this;
                this.label = 1;
                if (flowM10944catch.collect(new FlowCollector() { // from class: com.example.viewmodel.RadinViewModel.bootstrapSubscriptionAndV2.2.2
                    @Override // kotlinx.coroutines.flow.FlowCollector
                    public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                        return emit((CloudSubscription) obj2, (Continuation<? super Unit>) continuation);
                    }

                    public final Object emit(CloudSubscription cloudSubscription, Continuation<? super Unit> continuation) {
                        radinViewModel._subscription.setValue(cloudSubscription);
                        if (cloudSubscription != null && cloudSubscription.isAdmin()) {
                            radinViewModel.startAdminObservers();
                        }
                        return Unit.INSTANCE;
                    }
                }, this) == coroutine_suspended) {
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

        /* JADX INFO: renamed from: com.example.viewmodel.RadinViewModel$bootstrapSubscriptionAndV2$2$1, reason: invalid class name */
        /* JADX INFO: compiled from: RadinViewModel.kt */
        @Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\u0010\u0000\u001a\u00020\u0001*\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u00022\u0006\u0010\u0004\u001a\u00020\u0005H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/flow/FlowCollector;", "Lcom/example/data/model/CloudSubscription;", "e", ""}, k = 3, mv = {2, 4, 0}, xi = 1328)
        @DebugMetadata(c = "com.example.viewmodel.RadinViewModel$bootstrapSubscriptionAndV2$2$1", f = "RadinViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
        static final class AnonymousClass1 extends SuspendLambda implements Function3<FlowCollector<? super CloudSubscription>, Throwable, Continuation<? super Unit>, Object> {
            /* synthetic */ Object L$0;
            int label;

            AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
                super(3, continuation);
            }

            @Override // kotlin.jvm.functions.Function3
            public final Object invoke(FlowCollector<? super CloudSubscription> flowCollector, Throwable th, Continuation<? super Unit> continuation) {
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(continuation);
                anonymousClass1.L$0 = th;
                return anonymousClass1.invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) throws Throwable {
                Throwable th = (Throwable) this.L$0;
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                if (th instanceof CancellationException) {
                    Iterator it = SequencesKt.generateSequence(th, (Function1<? super Throwable, ? extends Throwable>) new Function1() { // from class: com.example.viewmodel.RadinViewModel$bootstrapSubscriptionAndV2$2$1$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj2) {
                            return ((Throwable) obj2).getCause();
                        }
                    }).iterator();
                    while (it.hasNext()) {
                        if (((Throwable) it.next()) instanceof FirebaseFirestoreException) {
                        }
                    }
                    throw th;
                }
                Log.w("RadinViewModel", "Subscription stream stopped: " + th.getMessage());
                return Unit.INSTANCE;
            }
        }
    }

    /* JADX INFO: renamed from: com.example.viewmodel.RadinViewModel$bootstrapSubscriptionAndV2$3, reason: invalid class name */
    /* JADX INFO: compiled from: RadinViewModel.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 4, 0}, xi = 1328)
    @DebugMetadata(c = "com.example.viewmodel.RadinViewModel$bootstrapSubscriptionAndV2$3", f = "RadinViewModel.kt", i = {}, l = {1169}, m = "invokeSuspend", n = {}, nl = {1170}, s = {}, v = 2)
    static final class AnonymousClass3 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        AnonymousClass3(Continuation<? super AnonymousClass3> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return RadinViewModel.this.new AnonymousClass3(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass3) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                Flow flowM10944catch = FlowKt.m10944catch(RadinViewModel.this.getSubRepo().observeSystemConfig(), new AnonymousClass1(null));
                final RadinViewModel radinViewModel = RadinViewModel.this;
                this.label = 1;
                if (flowM10944catch.collect(new FlowCollector() { // from class: com.example.viewmodel.RadinViewModel.bootstrapSubscriptionAndV2.3.2
                    public final Object emit(CloudSystemConfig cloudSystemConfig, Continuation<? super Unit> continuation) {
                        radinViewModel._systemConfig.setValue(cloudSystemConfig);
                        return Unit.INSTANCE;
                    }

                    @Override // kotlinx.coroutines.flow.FlowCollector
                    public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                        return emit((CloudSystemConfig) obj2, (Continuation<? super Unit>) continuation);
                    }
                }, this) == coroutine_suspended) {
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

        /* JADX INFO: renamed from: com.example.viewmodel.RadinViewModel$bootstrapSubscriptionAndV2$3$1, reason: invalid class name */
        /* JADX INFO: compiled from: RadinViewModel.kt */
        @Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\u0010\u0000\u001a\u00020\u0001*\b\u0012\u0004\u0012\u00020\u00030\u00022\u0006\u0010\u0004\u001a\u00020\u0005H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/flow/FlowCollector;", "Lcom/example/data/model/CloudSystemConfig;", "e", ""}, k = 3, mv = {2, 4, 0}, xi = 1328)
        @DebugMetadata(c = "com.example.viewmodel.RadinViewModel$bootstrapSubscriptionAndV2$3$1", f = "RadinViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
        static final class AnonymousClass1 extends SuspendLambda implements Function3<FlowCollector<? super CloudSystemConfig>, Throwable, Continuation<? super Unit>, Object> {
            /* synthetic */ Object L$0;
            int label;

            AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
                super(3, continuation);
            }

            @Override // kotlin.jvm.functions.Function3
            public final Object invoke(FlowCollector<? super CloudSystemConfig> flowCollector, Throwable th, Continuation<? super Unit> continuation) {
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(continuation);
                anonymousClass1.L$0 = th;
                return anonymousClass1.invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) throws Throwable {
                Throwable th = (Throwable) this.L$0;
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                if (th instanceof CancellationException) {
                    throw th;
                }
                return Unit.INSTANCE;
            }
        }
    }

    /* JADX INFO: renamed from: com.example.viewmodel.RadinViewModel$bootstrapSubscriptionAndV2$4, reason: invalid class name */
    /* JADX INFO: compiled from: RadinViewModel.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 4, 0}, xi = 1328)
    @DebugMetadata(c = "com.example.viewmodel.RadinViewModel$bootstrapSubscriptionAndV2$4", f = "RadinViewModel.kt", i = {}, l = {1175}, m = "invokeSuspend", n = {}, nl = {1180}, s = {}, v = 2)
    static final class AnonymousClass4 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        AnonymousClass4(Continuation<? super AnonymousClass4> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return RadinViewModel.this.new AnonymousClass4(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass4) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                this.label = 1;
                if (FlowKt.m10944catch(RadinViewModel.this.getSubRepo().observeUserCustomPersonalities(), new AnonymousClass1(null)).collect(new AnonymousClass2(RadinViewModel.this), this) == coroutine_suspended) {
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

        /* JADX INFO: renamed from: com.example.viewmodel.RadinViewModel$bootstrapSubscriptionAndV2$4$1, reason: invalid class name */
        /* JADX INFO: compiled from: RadinViewModel.kt */
        @Metadata(d1 = {"\u0000\u0018\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\u0010\u0000\u001a\u00020\u0001*\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u00022\u0006\u0010\u0005\u001a\u00020\u0006H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/flow/FlowCollector;", "", "Lcom/example/data/model/CloudPersonality;", "e", ""}, k = 3, mv = {2, 4, 0}, xi = 1328)
        @DebugMetadata(c = "com.example.viewmodel.RadinViewModel$bootstrapSubscriptionAndV2$4$1", f = "RadinViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
        static final class AnonymousClass1 extends SuspendLambda implements Function3<FlowCollector<? super List<? extends CloudPersonality>>, Throwable, Continuation<? super Unit>, Object> {
            /* synthetic */ Object L$0;
            int label;

            AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
                super(3, continuation);
            }

            @Override // kotlin.jvm.functions.Function3
            public /* bridge */ /* synthetic */ Object invoke(FlowCollector<? super List<? extends CloudPersonality>> flowCollector, Throwable th, Continuation<? super Unit> continuation) {
                return invoke2((FlowCollector<? super List<CloudPersonality>>) flowCollector, th, continuation);
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final Object invoke2(FlowCollector<? super List<CloudPersonality>> flowCollector, Throwable th, Continuation<? super Unit> continuation) {
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(continuation);
                anonymousClass1.L$0 = th;
                return anonymousClass1.invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) throws Throwable {
                Throwable th = (Throwable) this.L$0;
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                if (th instanceof CancellationException) {
                    throw th;
                }
                return Unit.INSTANCE;
            }
        }

        /* JADX INFO: renamed from: com.example.viewmodel.RadinViewModel$bootstrapSubscriptionAndV2$4$2, reason: invalid class name */
        /* JADX INFO: compiled from: RadinViewModel.kt */
        @Metadata(k = 3, mv = {2, 4, 0}, xi = 1328)
        static final class AnonymousClass2<T> implements FlowCollector {
            final /* synthetic */ RadinViewModel this$0;

            AnonymousClass2(RadinViewModel radinViewModel) {
                this.this$0 = radinViewModel;
            }

            @Override // kotlinx.coroutines.flow.FlowCollector
            public /* bridge */ /* synthetic */ Object emit(Object obj, Continuation continuation) {
                return emit((List<CloudPersonality>) obj, (Continuation<? super Unit>) continuation);
            }

            /* JADX WARN: Code duplicated, block: B:7:0x0014  */
            public final Object emit(List<CloudPersonality> list, Continuation<? super Unit> continuation) {
                RadinViewModel$bootstrapSubscriptionAndV2$4$2$emit$1 radinViewModel$bootstrapSubscriptionAndV2$4$2$emit$1;
                List<CloudPersonality> list2;
                Iterator<CloudPersonality> it;
                if (continuation instanceof RadinViewModel$bootstrapSubscriptionAndV2$4$2$emit$1) {
                    radinViewModel$bootstrapSubscriptionAndV2$4$2$emit$1 = (RadinViewModel$bootstrapSubscriptionAndV2$4$2$emit$1) continuation;
                    if ((radinViewModel$bootstrapSubscriptionAndV2$4$2$emit$1.label & Integer.MIN_VALUE) != 0) {
                        radinViewModel$bootstrapSubscriptionAndV2$4$2$emit$1.label -= Integer.MIN_VALUE;
                    } else {
                        radinViewModel$bootstrapSubscriptionAndV2$4$2$emit$1 = new RadinViewModel$bootstrapSubscriptionAndV2$4$2$emit$1(this, continuation);
                    }
                } else {
                    radinViewModel$bootstrapSubscriptionAndV2$4$2$emit$1 = new RadinViewModel$bootstrapSubscriptionAndV2$4$2$emit$1(this, continuation);
                }
                Object obj = radinViewModel$bootstrapSubscriptionAndV2$4$2$emit$1.result;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = radinViewModel$bootstrapSubscriptionAndV2$4$2$emit$1.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    list2 = list;
                    it = list.iterator();
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    it = (Iterator) radinViewModel$bootstrapSubscriptionAndV2$4$2$emit$1.L$1;
                    List<CloudPersonality> list3 = (List) radinViewModel$bootstrapSubscriptionAndV2$4$2$emit$1.L$0;
                    ResultKt.throwOnFailure(obj);
                    list2 = list3;
                }
                while (it.hasNext()) {
                    CloudPersonality next = it.next();
                    CustomPersonalityDao customPersonalityDao = this.this$0.customPersonalityDao;
                    RadinViewModel radinViewModel = this.this$0;
                    CustomPersonalityEntity entity = radinViewModel.toEntity(next, false, radinViewModel.userId);
                    radinViewModel$bootstrapSubscriptionAndV2$4$2$emit$1.L$0 = SpillingKt.nullOutSpilledVariable(list2);
                    radinViewModel$bootstrapSubscriptionAndV2$4$2$emit$1.L$1 = it;
                    radinViewModel$bootstrapSubscriptionAndV2$4$2$emit$1.L$2 = SpillingKt.nullOutSpilledVariable(next);
                    radinViewModel$bootstrapSubscriptionAndV2$4$2$emit$1.label = 1;
                    if (customPersonalityDao.upsert(entity, radinViewModel$bootstrapSubscriptionAndV2$4$2$emit$1) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
                return Unit.INSTANCE;
            }
        }
    }

    /* JADX INFO: renamed from: com.example.viewmodel.RadinViewModel$bootstrapSubscriptionAndV2$5, reason: invalid class name */
    /* JADX INFO: compiled from: RadinViewModel.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 4, 0}, xi = 1328)
    @DebugMetadata(c = "com.example.viewmodel.RadinViewModel$bootstrapSubscriptionAndV2$5", f = "RadinViewModel.kt", i = {}, l = {1185}, m = "invokeSuspend", n = {}, nl = {1190}, s = {}, v = 2)
    static final class AnonymousClass5 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        AnonymousClass5(Continuation<? super AnonymousClass5> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return RadinViewModel.this.new AnonymousClass5(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass5) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                this.label = 1;
                if (FlowKt.m10944catch(RadinViewModel.this.getSubRepo().observeGlobalAdminPersonalities(), new AnonymousClass1(null)).collect(new AnonymousClass2(RadinViewModel.this), this) == coroutine_suspended) {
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

        /* JADX INFO: renamed from: com.example.viewmodel.RadinViewModel$bootstrapSubscriptionAndV2$5$1, reason: invalid class name */
        /* JADX INFO: compiled from: RadinViewModel.kt */
        @Metadata(d1 = {"\u0000\u0018\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\u0010\u0000\u001a\u00020\u0001*\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u00022\u0006\u0010\u0005\u001a\u00020\u0006H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/flow/FlowCollector;", "", "Lcom/example/data/model/CloudPersonality;", "e", ""}, k = 3, mv = {2, 4, 0}, xi = 1328)
        @DebugMetadata(c = "com.example.viewmodel.RadinViewModel$bootstrapSubscriptionAndV2$5$1", f = "RadinViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
        static final class AnonymousClass1 extends SuspendLambda implements Function3<FlowCollector<? super List<? extends CloudPersonality>>, Throwable, Continuation<? super Unit>, Object> {
            /* synthetic */ Object L$0;
            int label;

            AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
                super(3, continuation);
            }

            @Override // kotlin.jvm.functions.Function3
            public /* bridge */ /* synthetic */ Object invoke(FlowCollector<? super List<? extends CloudPersonality>> flowCollector, Throwable th, Continuation<? super Unit> continuation) {
                return invoke2((FlowCollector<? super List<CloudPersonality>>) flowCollector, th, continuation);
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final Object invoke2(FlowCollector<? super List<CloudPersonality>> flowCollector, Throwable th, Continuation<? super Unit> continuation) {
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(continuation);
                anonymousClass1.L$0 = th;
                return anonymousClass1.invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) throws Throwable {
                Throwable th = (Throwable) this.L$0;
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                if (th instanceof CancellationException) {
                    throw th;
                }
                return Unit.INSTANCE;
            }
        }

        /* JADX INFO: renamed from: com.example.viewmodel.RadinViewModel$bootstrapSubscriptionAndV2$5$2, reason: invalid class name */
        /* JADX INFO: compiled from: RadinViewModel.kt */
        @Metadata(k = 3, mv = {2, 4, 0}, xi = 1328)
        static final class AnonymousClass2<T> implements FlowCollector {
            final /* synthetic */ RadinViewModel this$0;

            AnonymousClass2(RadinViewModel radinViewModel) {
                this.this$0 = radinViewModel;
            }

            @Override // kotlinx.coroutines.flow.FlowCollector
            public /* bridge */ /* synthetic */ Object emit(Object obj, Continuation continuation) {
                return emit((List<CloudPersonality>) obj, (Continuation<? super Unit>) continuation);
            }

            /* JADX WARN: Code duplicated, block: B:7:0x0014  */
            public final Object emit(List<CloudPersonality> list, Continuation<? super Unit> continuation) {
                RadinViewModel$bootstrapSubscriptionAndV2$5$2$emit$1 radinViewModel$bootstrapSubscriptionAndV2$5$2$emit$1;
                List<CloudPersonality> list2;
                Iterator<CloudPersonality> it;
                if (continuation instanceof RadinViewModel$bootstrapSubscriptionAndV2$5$2$emit$1) {
                    radinViewModel$bootstrapSubscriptionAndV2$5$2$emit$1 = (RadinViewModel$bootstrapSubscriptionAndV2$5$2$emit$1) continuation;
                    if ((radinViewModel$bootstrapSubscriptionAndV2$5$2$emit$1.label & Integer.MIN_VALUE) != 0) {
                        radinViewModel$bootstrapSubscriptionAndV2$5$2$emit$1.label -= Integer.MIN_VALUE;
                    } else {
                        radinViewModel$bootstrapSubscriptionAndV2$5$2$emit$1 = new RadinViewModel$bootstrapSubscriptionAndV2$5$2$emit$1(this, continuation);
                    }
                } else {
                    radinViewModel$bootstrapSubscriptionAndV2$5$2$emit$1 = new RadinViewModel$bootstrapSubscriptionAndV2$5$2$emit$1(this, continuation);
                }
                Object obj = radinViewModel$bootstrapSubscriptionAndV2$5$2$emit$1.result;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = radinViewModel$bootstrapSubscriptionAndV2$5$2$emit$1.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    list2 = list;
                    it = list.iterator();
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    it = (Iterator) radinViewModel$bootstrapSubscriptionAndV2$5$2$emit$1.L$1;
                    List<CloudPersonality> list3 = (List) radinViewModel$bootstrapSubscriptionAndV2$5$2$emit$1.L$0;
                    ResultKt.throwOnFailure(obj);
                    list2 = list3;
                }
                while (it.hasNext()) {
                    CloudPersonality next = it.next();
                    CustomPersonalityDao customPersonalityDao = this.this$0.customPersonalityDao;
                    CustomPersonalityEntity entity = this.this$0.toEntity(next, true, next.getUserId());
                    radinViewModel$bootstrapSubscriptionAndV2$5$2$emit$1.L$0 = SpillingKt.nullOutSpilledVariable(list2);
                    radinViewModel$bootstrapSubscriptionAndV2$5$2$emit$1.L$1 = it;
                    radinViewModel$bootstrapSubscriptionAndV2$5$2$emit$1.L$2 = SpillingKt.nullOutSpilledVariable(next);
                    radinViewModel$bootstrapSubscriptionAndV2$5$2$emit$1.label = 1;
                    if (customPersonalityDao.upsert(entity, radinViewModel$bootstrapSubscriptionAndV2$5$2$emit$1) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
                return Unit.INSTANCE;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void startAdminObservers() {
        if (this.adminObserversStarted) {
            return;
        }
        this.adminObserversStarted = true;
        RadinViewModel radinViewModel = this;
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(radinViewModel), null, null, new C05451(null), 3, null);
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(radinViewModel), null, null, new C05462(null), 3, null);
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(radinViewModel), null, null, new C05473(null), 3, null);
    }

    /* JADX INFO: renamed from: com.example.viewmodel.RadinViewModel$startAdminObservers$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: RadinViewModel.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 4, 0}, xi = 1328)
    @DebugMetadata(c = "com.example.viewmodel.RadinViewModel$startAdminObservers$1", f = "RadinViewModel.kt", i = {}, l = {1199}, m = "invokeSuspend", n = {}, nl = {WindowSizeClass.WIDTH_DP_LARGE_LOWER_BOUND}, s = {}, v = 2)
    static final class C05451 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        C05451(Continuation<? super C05451> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return RadinViewModel.this.new C05451(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C05451) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                Flow flowM10944catch = FlowKt.m10944catch(RadinViewModel.this.getSubRepo().observeAllSubscriptionsForAdmin(), new C00911(null));
                final RadinViewModel radinViewModel = RadinViewModel.this;
                this.label = 1;
                if (flowM10944catch.collect(new FlowCollector() { // from class: com.example.viewmodel.RadinViewModel.startAdminObservers.1.2
                    @Override // kotlinx.coroutines.flow.FlowCollector
                    public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                        return emit((List<CloudSubscription>) obj2, (Continuation<? super Unit>) continuation);
                    }

                    public final Object emit(List<CloudSubscription> list, Continuation<? super Unit> continuation) {
                        radinViewModel._adminUsers.setValue(list);
                        return Unit.INSTANCE;
                    }
                }, this) == coroutine_suspended) {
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

        /* JADX INFO: renamed from: com.example.viewmodel.RadinViewModel$startAdminObservers$1$1, reason: invalid class name and collision with other inner class name */
        /* JADX INFO: compiled from: RadinViewModel.kt */
        @Metadata(d1 = {"\u0000\u0018\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\u0010\u0000\u001a\u00020\u0001*\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u00022\u0006\u0010\u0005\u001a\u00020\u0006H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/flow/FlowCollector;", "", "Lcom/example/data/model/CloudSubscription;", "e", ""}, k = 3, mv = {2, 4, 0}, xi = 1328)
        @DebugMetadata(c = "com.example.viewmodel.RadinViewModel$startAdminObservers$1$1", f = "RadinViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
        static final class C00911 extends SuspendLambda implements Function3<FlowCollector<? super List<? extends CloudSubscription>>, Throwable, Continuation<? super Unit>, Object> {
            /* synthetic */ Object L$0;
            int label;

            C00911(Continuation<? super C00911> continuation) {
                super(3, continuation);
            }

            @Override // kotlin.jvm.functions.Function3
            public /* bridge */ /* synthetic */ Object invoke(FlowCollector<? super List<? extends CloudSubscription>> flowCollector, Throwable th, Continuation<? super Unit> continuation) {
                return invoke2((FlowCollector<? super List<CloudSubscription>>) flowCollector, th, continuation);
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final Object invoke2(FlowCollector<? super List<CloudSubscription>> flowCollector, Throwable th, Continuation<? super Unit> continuation) {
                C00911 c00911 = new C00911(continuation);
                c00911.L$0 = th;
                return c00911.invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) throws Throwable {
                Throwable th = (Throwable) this.L$0;
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                if (th instanceof CancellationException) {
                    throw th;
                }
                return Unit.INSTANCE;
            }
        }
    }

    /* JADX INFO: renamed from: com.example.viewmodel.RadinViewModel$startAdminObservers$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: RadinViewModel.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 4, 0}, xi = 1328)
    @DebugMetadata(c = "com.example.viewmodel.RadinViewModel$startAdminObservers$2", f = "RadinViewModel.kt", i = {}, l = {1204}, m = "invokeSuspend", n = {}, nl = {1205}, s = {}, v = 2)
    static final class C05462 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        C05462(Continuation<? super C05462> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return RadinViewModel.this.new C05462(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C05462) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                Flow flowM10944catch = FlowKt.m10944catch(RadinViewModel.this.getSubRepo().observeAllReferralCodesForAdmin(), new AnonymousClass1(null));
                final RadinViewModel radinViewModel = RadinViewModel.this;
                this.label = 1;
                if (flowM10944catch.collect(new FlowCollector() { // from class: com.example.viewmodel.RadinViewModel.startAdminObservers.2.2
                    @Override // kotlinx.coroutines.flow.FlowCollector
                    public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                        return emit((List<CloudReferralCode>) obj2, (Continuation<? super Unit>) continuation);
                    }

                    public final Object emit(List<CloudReferralCode> list, Continuation<? super Unit> continuation) {
                        radinViewModel._adminReferralCodes.setValue(list);
                        return Unit.INSTANCE;
                    }
                }, this) == coroutine_suspended) {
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

        /* JADX INFO: renamed from: com.example.viewmodel.RadinViewModel$startAdminObservers$2$1, reason: invalid class name */
        /* JADX INFO: compiled from: RadinViewModel.kt */
        @Metadata(d1 = {"\u0000\u0018\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\u0010\u0000\u001a\u00020\u0001*\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u00022\u0006\u0010\u0005\u001a\u00020\u0006H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/flow/FlowCollector;", "", "Lcom/example/data/model/CloudReferralCode;", "e", ""}, k = 3, mv = {2, 4, 0}, xi = 1328)
        @DebugMetadata(c = "com.example.viewmodel.RadinViewModel$startAdminObservers$2$1", f = "RadinViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
        static final class AnonymousClass1 extends SuspendLambda implements Function3<FlowCollector<? super List<? extends CloudReferralCode>>, Throwable, Continuation<? super Unit>, Object> {
            /* synthetic */ Object L$0;
            int label;

            AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
                super(3, continuation);
            }

            @Override // kotlin.jvm.functions.Function3
            public /* bridge */ /* synthetic */ Object invoke(FlowCollector<? super List<? extends CloudReferralCode>> flowCollector, Throwable th, Continuation<? super Unit> continuation) {
                return invoke2((FlowCollector<? super List<CloudReferralCode>>) flowCollector, th, continuation);
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final Object invoke2(FlowCollector<? super List<CloudReferralCode>> flowCollector, Throwable th, Continuation<? super Unit> continuation) {
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(continuation);
                anonymousClass1.L$0 = th;
                return anonymousClass1.invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) throws Throwable {
                Throwable th = (Throwable) this.L$0;
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                if (th instanceof CancellationException) {
                    throw th;
                }
                return Unit.INSTANCE;
            }
        }
    }

    /* JADX INFO: renamed from: com.example.viewmodel.RadinViewModel$startAdminObservers$3, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: RadinViewModel.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 4, 0}, xi = 1328)
    @DebugMetadata(c = "com.example.viewmodel.RadinViewModel$startAdminObservers$3", f = "RadinViewModel.kt", i = {}, l = {1209}, m = "invokeSuspend", n = {}, nl = {1210}, s = {}, v = 2)
    static final class C05473 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        C05473(Continuation<? super C05473> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return RadinViewModel.this.new C05473(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C05473) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                Flow flowM10944catch = FlowKt.m10944catch(RadinViewModel.this.getSubRepo().observeServiceLogsForAdmin(), new AnonymousClass1(null));
                final RadinViewModel radinViewModel = RadinViewModel.this;
                this.label = 1;
                if (flowM10944catch.collect(new FlowCollector() { // from class: com.example.viewmodel.RadinViewModel.startAdminObservers.3.2
                    @Override // kotlinx.coroutines.flow.FlowCollector
                    public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                        return emit((List<CloudServiceLog>) obj2, (Continuation<? super Unit>) continuation);
                    }

                    public final Object emit(List<CloudServiceLog> list, Continuation<? super Unit> continuation) {
                        radinViewModel._adminServiceLogs.setValue(list);
                        return Unit.INSTANCE;
                    }
                }, this) == coroutine_suspended) {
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

        /* JADX INFO: renamed from: com.example.viewmodel.RadinViewModel$startAdminObservers$3$1, reason: invalid class name */
        /* JADX INFO: compiled from: RadinViewModel.kt */
        @Metadata(d1 = {"\u0000\u0018\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\u0010\u0000\u001a\u00020\u0001*\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u00022\u0006\u0010\u0005\u001a\u00020\u0006H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/flow/FlowCollector;", "", "Lcom/example/data/model/CloudServiceLog;", "e", ""}, k = 3, mv = {2, 4, 0}, xi = 1328)
        @DebugMetadata(c = "com.example.viewmodel.RadinViewModel$startAdminObservers$3$1", f = "RadinViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
        static final class AnonymousClass1 extends SuspendLambda implements Function3<FlowCollector<? super List<? extends CloudServiceLog>>, Throwable, Continuation<? super Unit>, Object> {
            /* synthetic */ Object L$0;
            int label;

            AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
                super(3, continuation);
            }

            @Override // kotlin.jvm.functions.Function3
            public /* bridge */ /* synthetic */ Object invoke(FlowCollector<? super List<? extends CloudServiceLog>> flowCollector, Throwable th, Continuation<? super Unit> continuation) {
                return invoke2((FlowCollector<? super List<CloudServiceLog>>) flowCollector, th, continuation);
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final Object invoke2(FlowCollector<? super List<CloudServiceLog>> flowCollector, Throwable th, Continuation<? super Unit> continuation) {
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(continuation);
                anonymousClass1.L$0 = th;
                return anonymousClass1.invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) throws Throwable {
                Throwable th = (Throwable) this.L$0;
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                if (th instanceof CancellationException) {
                    throw th;
                }
                return Unit.INSTANCE;
            }
        }
    }

    /* JADX INFO: renamed from: com.example.viewmodel.RadinViewModel$refreshSubscriptionSync$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: RadinViewModel.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 4, 0}, xi = 1328)
    @DebugMetadata(c = "com.example.viewmodel.RadinViewModel$refreshSubscriptionSync$1", f = "RadinViewModel.kt", i = {}, l = {MimesKt.INITIAL_MIMES_LIST_SIZE}, m = "invokeSuspend", n = {}, nl = {1216}, s = {}, v = 2)
    static final class C05341 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        C05341(Continuation<? super C05341> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return RadinViewModel.this.new C05341(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C05341) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM8663ensureSubscriptionAndSyncClock0E7RQCE;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                this.label = 1;
                objM8663ensureSubscriptionAndSyncClock0E7RQCE = RadinViewModel.this.getSubRepo().m8663ensureSubscriptionAndSyncClock0E7RQCE(RadinViewModel.this.userDisplayName, RadinViewModel.this.userEmail, this);
                if (objM8663ensureSubscriptionAndSyncClock0E7RQCE == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                objM8663ensureSubscriptionAndSyncClock0E7RQCE = ((Result) obj).getValue();
            }
            RadinViewModel radinViewModel = RadinViewModel.this;
            if (Result.m9352isSuccessimpl(objM8663ensureSubscriptionAndSyncClock0E7RQCE)) {
                Pair pair = (Pair) objM8663ensureSubscriptionAndSyncClock0E7RQCE;
                CloudSubscription cloudSubscription = (CloudSubscription) pair.component1();
                long jLongValue = ((Number) pair.component2()).longValue();
                radinViewModel._subscription.setValue(cloudSubscription);
                radinViewModel._serverTimeOffsetMs.setValue(Boxing.boxLong(jLongValue));
                radinViewModel.showToast(Intrinsics.areEqual(radinViewModel.getSettings().getValue().getLanguage(), "fa") ? "وضعیت اشتراک با سرور همگام شد" : "Subscription synced with server");
            }
            RadinViewModel radinViewModel2 = RadinViewModel.this;
            Throwable thM9348exceptionOrNullimpl = Result.m9348exceptionOrNullimpl(objM8663ensureSubscriptionAndSyncClock0E7RQCE);
            if (thM9348exceptionOrNullimpl != null) {
                String localizedMessage = thM9348exceptionOrNullimpl.getLocalizedMessage();
                if (localizedMessage == null) {
                    localizedMessage = "Sync failed";
                }
                radinViewModel2.showToast(localizedMessage);
            }
            return Unit.INSTANCE;
        }
    }

    public final void refreshSubscriptionSync() {
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new C05341(null), 3, null);
    }

    public final void redeemReferralCode(String rawCode) {
        Intrinsics.checkNotNullParameter(rawCode, "rawCode");
        if (StringsKt.isBlank(rawCode)) {
            return;
        }
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new C05331(rawCode, Intrinsics.areEqual(this.settings.getValue().getLanguage(), "fa"), null), 3, null);
    }

    /* JADX INFO: renamed from: com.example.viewmodel.RadinViewModel$redeemReferralCode$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: RadinViewModel.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 4, 0}, xi = 1328)
    @DebugMetadata(c = "com.example.viewmodel.RadinViewModel$redeemReferralCode$1", f = "RadinViewModel.kt", i = {1, 1}, l = {1231, 1235}, m = "invokeSuspend", n = {"res", NotificationCompat.CATEGORY_MESSAGE}, nl = {1232, 1236}, s = {"L$0", "L$3"}, v = 2)
    static final class C05331 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ boolean $isFa;
        final /* synthetic */ String $rawCode;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C05331(String str, boolean z, Continuation<? super C05331> continuation) {
            super(2, continuation);
            this.$rawCode = str;
            this.$isFa = z;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return RadinViewModel.this.new C05331(this.$rawCode, this.$isFa, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C05331) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code duplicated, block: B:21:0x009d  */
        /* JADX WARN: Code duplicated, block: B:23:0x00c7  */
        /* JADX WARN: Code duplicated, block: B:26:0x00d4  */
        /* JADX WARN: Code duplicated, block: B:28:0x00da A[DONT_INVERT] */
        /* JADX WARN: Code duplicated, block: B:29:0x00dc  */
        /* JADX WARN: Code duplicated, block: B:30:0x00df  */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM8665redeemReferralCodeyxL6bBk;
            Object obj2;
            RadinViewModel radinViewModel;
            Object value;
            boolean z;
            RadinViewModel radinViewModel2;
            Throwable thM9348exceptionOrNullimpl;
            String localizedMessage;
            CloudSubscription cloudSubscription;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                this.label = 1;
                objM8665redeemReferralCodeyxL6bBk = RadinViewModel.this.getSubRepo().m8665redeemReferralCodeyxL6bBk(this.$rawCode, RadinViewModel.this.userDisplayName, RadinViewModel.this.userEmail, this.$isFa, this);
                if (objM8665redeemReferralCodeyxL6bBk != coroutine_suspended) {
                }
                return coroutine_suspended;
            }
            if (i == 1) {
                ResultKt.throwOnFailure(obj);
                objM8665redeemReferralCodeyxL6bBk = ((Result) obj).getValue();
            } else {
                if (i != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                radinViewModel = (RadinViewModel) this.L$2;
                obj2 = this.L$1;
                ResultKt.throwOnFailure(obj);
                value = ((Result) obj).getValue();
            }
            if (Result.m9352isSuccessimpl(value)) {
                Pair pair = (Pair) value;
                cloudSubscription = (CloudSubscription) pair.component1();
                long jLongValue = ((Number) pair.component2()).longValue();
                radinViewModel._subscription.setValue(cloudSubscription);
                radinViewModel._serverTimeOffsetMs.setValue(Boxing.boxLong(jLongValue));
                if (cloudSubscription.isAdmin()) {
                    radinViewModel.startAdminObservers();
                }
            }
            z = this.$isFa;
            radinViewModel2 = RadinViewModel.this;
            thM9348exceptionOrNullimpl = Result.m9348exceptionOrNullimpl(obj2);
            if (thM9348exceptionOrNullimpl != null) {
                localizedMessage = thM9348exceptionOrNullimpl.getLocalizedMessage();
                if (localizedMessage == null) {
                    if (z) {
                        localizedMessage = "کد معرف نامعتبر است.";
                    } else {
                        localizedMessage = "Invalid referral code.";
                    }
                }
                radinViewModel2._referralStatusMessage.setValue(localizedMessage);
                radinViewModel2.showToast(localizedMessage);
            }
            return Unit.INSTANCE;
            obj2 = objM8665redeemReferralCodeyxL6bBk;
            RadinViewModel radinViewModel3 = RadinViewModel.this;
            if (Result.m9352isSuccessimpl(obj2)) {
                String str = (String) obj2;
                radinViewModel3._referralStatusMessage.setValue(str);
                radinViewModel3.showToast(str);
                RadinSubscriptionRepository subRepo = radinViewModel3.getSubRepo();
                String str2 = radinViewModel3.userDisplayName;
                String str3 = radinViewModel3.userEmail;
                this.L$0 = SpillingKt.nullOutSpilledVariable(obj2);
                this.L$1 = obj2;
                this.L$2 = radinViewModel3;
                this.L$3 = SpillingKt.nullOutSpilledVariable(str);
                this.label = 2;
                Object objM8663ensureSubscriptionAndSyncClock0E7RQCE = subRepo.m8663ensureSubscriptionAndSyncClock0E7RQCE(str2, str3, this);
                if (objM8663ensureSubscriptionAndSyncClock0E7RQCE != coroutine_suspended) {
                    radinViewModel = radinViewModel3;
                    value = objM8663ensureSubscriptionAndSyncClock0E7RQCE;
                    if (Result.m9352isSuccessimpl(value)) {
                        Pair pair2 = (Pair) value;
                        cloudSubscription = (CloudSubscription) pair2.component1();
                        long jLongValue2 = ((Number) pair2.component2()).longValue();
                        radinViewModel._subscription.setValue(cloudSubscription);
                        radinViewModel._serverTimeOffsetMs.setValue(Boxing.boxLong(jLongValue2));
                        if (cloudSubscription.isAdmin()) {
                            radinViewModel.startAdminObservers();
                        }
                    }
                }
                return coroutine_suspended;
            }
            z = this.$isFa;
            radinViewModel2 = RadinViewModel.this;
            thM9348exceptionOrNullimpl = Result.m9348exceptionOrNullimpl(obj2);
            if (thM9348exceptionOrNullimpl != null) {
                localizedMessage = thM9348exceptionOrNullimpl.getLocalizedMessage();
                if (localizedMessage == null) {
                    if (z) {
                        localizedMessage = "کد معرف نامعتبر است.";
                    } else {
                        localizedMessage = "Invalid referral code.";
                    }
                }
                radinViewModel2._referralStatusMessage.setValue(localizedMessage);
                radinViewModel2.showToast(localizedMessage);
            }
            return Unit.INSTANCE;
        }
    }

    public final void clearReferralStatus() {
        this._referralStatusMessage.setValue(null);
    }

    public final void selectModelSlot(int slot) {
        StringBuilder sb;
        StringBuilder sbAppend;
        String str;
        DualModelQuotaSnapshot value = this.dualQuota.getValue();
        ModelSlotStatus model2Status = slot == 2 ? value.getModel2Status() : value.getModel1Status();
        boolean zAreEqual = Intrinsics.areEqual(this.settings.getValue().getLanguage(), "fa");
        if (value.isUnlimited() || model2Status != ModelSlotStatus.COOLDOWN) {
            BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new C05411(slot, null), 3, null);
            return;
        }
        String remainingHms = ReferralHashUtil.INSTANCE.formatRemainingHms(slot == 2 ? value.getModel2RemainingMs() : value.getModel1RemainingMs());
        if (zAreEqual) {
            sb = new StringBuilder("مدل ");
            sbAppend = sb.append(slot);
            str = " در حالت انتظار است (";
        } else {
            sb = new StringBuilder("Model ");
            sbAppend = sb.append(slot);
            str = " on cooldown (";
        }
        showToast(sbAppend.append(str).append(remainingHms).append(")").toString());
    }

    /* JADX INFO: renamed from: com.example.viewmodel.RadinViewModel$selectModelSlot$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: RadinViewModel.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 4, 0}, xi = 1328)
    @DebugMetadata(c = "com.example.viewmodel.RadinViewModel$selectModelSlot$1", f = "RadinViewModel.kt", i = {}, l = {1262}, m = "invokeSuspend", n = {}, nl = {1263}, s = {}, v = 2)
    static final class C05411 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ int $slot;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C05411(int i, Continuation<? super C05411> continuation) {
            super(2, continuation);
            this.$slot = i;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return RadinViewModel.this.new C05411(this.$slot, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C05411) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                this.label = 1;
                if (RadinViewModel.this.getSettingsPrefs().setActiveModelSlot(this.$slot, this) == coroutine_suspended) {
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
    }

    /* JADX INFO: renamed from: com.example.viewmodel.RadinViewModel$selectPersonality$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: RadinViewModel.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 4, 0}, xi = 1328)
    @DebugMetadata(c = "com.example.viewmodel.RadinViewModel$selectPersonality$1", f = "RadinViewModel.kt", i = {1, 2, 3, 3}, l = {1268, 1270, 1271, 1273}, m = "invokeSuspend", n = {"convId", "convId", "convId", "conv"}, nl = {1269, 1271, 1272, 1275}, s = {"L$2", "L$2", "L$0", "L$1"}, v = 2)
    static final class C05421 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $personalityId;
        Object L$0;
        Object L$1;
        Object L$2;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C05421(String str, Continuation<? super C05421> continuation) {
            super(2, continuation);
            this.$personalityId = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return RadinViewModel.this.new C05421(this.$personalityId, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C05421) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code duplicated, block: B:26:0x00b4  */
        /* JADX WARN: Code duplicated, block: B:29:0x00bb  */
        /* JADX WARN: Code restructure failed: missing block: B:32:0x00fb, code lost:
        
            if (r2.cloudRepo.m8654upsertConversationbMdYcbs(r1, r2, r3, r4, r10, r0, r13) == r8) goto L33;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r14) {
            /*
                Method dump skipped, instruction units count: 257
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.example.viewmodel.RadinViewModel.C05421.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    public final void selectPersonality(String personalityId) {
        Intrinsics.checkNotNullParameter(personalityId, "personalityId");
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new C05421(personalityId, null), 3, null);
    }

    public static /* synthetic */ void openPersonalityEditor$default(RadinViewModel radinViewModel, RadinPersonality radinPersonality, int i, Object obj) {
        if ((i & 1) != 0) {
            radinPersonality = null;
        }
        radinViewModel.openPersonalityEditor(radinPersonality);
    }

    public final void openPersonalityEditor(RadinPersonality existing) {
        this._editingPersonality.setValue(existing);
        navigateTo$default(this, AppScreen.PERSONALITY_EDITOR, false, 2, null);
    }

    public final void saveCustomPersonality(String existingId, String name, String nameFa, String shortDesc, String category, String tone, String responseLength, int formality, String writingStyle, String systemPrompt, String languagePref, String colorHex, String secondaryColorHex, String iconKey, boolean isGlobalAdmin, boolean selectAfterSave) {
        String str;
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(nameFa, "nameFa");
        Intrinsics.checkNotNullParameter(shortDesc, "shortDesc");
        Intrinsics.checkNotNullParameter(category, "category");
        Intrinsics.checkNotNullParameter(tone, "tone");
        Intrinsics.checkNotNullParameter(responseLength, "responseLength");
        Intrinsics.checkNotNullParameter(writingStyle, "writingStyle");
        Intrinsics.checkNotNullParameter(systemPrompt, "systemPrompt");
        Intrinsics.checkNotNullParameter(languagePref, "languagePref");
        Intrinsics.checkNotNullParameter(colorHex, "colorHex");
        Intrinsics.checkNotNullParameter(secondaryColorHex, "secondaryColorHex");
        Intrinsics.checkNotNullParameter(iconKey, "iconKey");
        if (existingId == null) {
            String str2 = isGlobalAdmin ? "gp" : "cp";
            String string = UUID.randomUUID().toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            str = str2 + "_" + StringsKt.take(StringsKt.replace$default(string, "-", "", false, 4, (Object) null), 12);
        } else {
            str = existingId;
        }
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new C05391(str, this, name, nameFa, shortDesc, category, tone, responseLength, formality, writingStyle, systemPrompt, languagePref, colorHex, secondaryColorHex, iconKey, isGlobalAdmin, System.currentTimeMillis(), selectAfterSave, null), 3, null);
    }

    /* JADX INFO: renamed from: com.example.viewmodel.RadinViewModel$saveCustomPersonality$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: RadinViewModel.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 4, 0}, xi = 1328)
    @DebugMetadata(c = "com.example.viewmodel.RadinViewModel$saveCustomPersonality$1", f = "RadinViewModel.kt", i = {0, 1}, l = {1325, 1326}, m = "invokeSuspend", n = {"entity", "entity"}, nl = {1326, 1343}, s = {"L$0", "L$0"}, v = 2)
    static final class C05391 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $category;
        final /* synthetic */ String $colorHex;
        final /* synthetic */ int $formality;
        final /* synthetic */ String $iconKey;
        final /* synthetic */ String $id;
        final /* synthetic */ boolean $isGlobalAdmin;
        final /* synthetic */ String $languagePref;
        final /* synthetic */ String $name;
        final /* synthetic */ String $nameFa;
        final /* synthetic */ long $now;
        final /* synthetic */ String $responseLength;
        final /* synthetic */ String $secondaryColorHex;
        final /* synthetic */ boolean $selectAfterSave;
        final /* synthetic */ String $shortDesc;
        final /* synthetic */ String $systemPrompt;
        final /* synthetic */ String $tone;
        final /* synthetic */ String $writingStyle;
        Object L$0;
        int label;
        final /* synthetic */ RadinViewModel this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C05391(String str, RadinViewModel radinViewModel, String str2, String str3, String str4, String str5, String str6, String str7, int i, String str8, String str9, String str10, String str11, String str12, String str13, boolean z, long j, boolean z2, Continuation<? super C05391> continuation) {
            super(2, continuation);
            this.$id = str;
            this.this$0 = radinViewModel;
            this.$name = str2;
            this.$nameFa = str3;
            this.$shortDesc = str4;
            this.$category = str5;
            this.$tone = str6;
            this.$responseLength = str7;
            this.$formality = i;
            this.$writingStyle = str8;
            this.$systemPrompt = str9;
            this.$languagePref = str10;
            this.$colorHex = str11;
            this.$secondaryColorHex = str12;
            this.$iconKey = str13;
            this.$isGlobalAdmin = z;
            this.$now = j;
            this.$selectAfterSave = z2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C05391(this.$id, this.this$0, this.$name, this.$nameFa, this.$shortDesc, this.$category, this.$tone, this.$responseLength, this.$formality, this.$writingStyle, this.$systemPrompt, this.$languagePref, this.$colorHex, this.$secondaryColorHex, this.$iconKey, this.$isGlobalAdmin, this.$now, this.$selectAfterSave, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C05391) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code restructure failed: missing block: B:36:0x0175, code lost:
        
            if (r26.this$0.getSubRepo().m8666upsertPersonalityDocY5yfBNE(r26.$id, r26.$isGlobalAdmin, r2.getName(), r2.getNameFa(), r2.getShortDesc(), r2.getCategory(), r2.getTone(), r2.getResponseLength(), r2.getFormality(), r2.getWritingStyle(), r2.getSystemPrompt(), r2.getLanguagePref(), r2.getColorHex(), r2.getSecondaryColorHex(), r2.getIconKey(), r26) == r1) goto L37;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r27) {
            /*
                Method dump skipped, instruction units count: 426
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.example.viewmodel.RadinViewModel.C05391.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    public final void duplicatePersonality(RadinPersonality source) {
        Intrinsics.checkNotNullParameter(source, "source");
        saveCustomPersonality(null, source.getName() + " COPY", source.getNameFa() + " (کپی)", source.getShortDescFa(), "CUSTOM", source.getTone(), source.getResponseLength(), source.getFormality(), source.getWritingStyle(), source.getSystemPrompt(), source.getLanguagePref(), source.getColorHex(), source.getSecondaryColorHex(), source.getIconKey(), false, true);
    }

    /* JADX INFO: renamed from: com.example.viewmodel.RadinViewModel$deleteCustomPersonality$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: RadinViewModel.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 4, 0}, xi = 1328)
    @DebugMetadata(c = "com.example.viewmodel.RadinViewModel$deleteCustomPersonality$1", f = "RadinViewModel.kt", i = {}, l = {1373, 1374}, m = "invokeSuspend", n = {}, nl = {1374, 1375}, s = {}, v = 2)
    static final class C05221 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $id;
        final /* synthetic */ boolean $isGlobalAdmin;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C05221(String str, boolean z, Continuation<? super C05221> continuation) {
            super(2, continuation);
            this.$id = str;
            this.$isGlobalAdmin = z;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return RadinViewModel.this.new C05221(this.$id, this.$isGlobalAdmin, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C05221) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code restructure failed: missing block: B:14:0x004d, code lost:
        
            if (r5.this$0.getSubRepo().m8662deletePersonalityDoc0E7RQCE(r5.$id, r5.$isGlobalAdmin, r5) == r0) goto L15;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r6) {
            /*
                r5 = this;
                java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r1 = r5.label
                r2 = 2
                r3 = 1
                if (r1 == 0) goto L23
                if (r1 == r3) goto L1f
                if (r1 != r2) goto L17
                kotlin.ResultKt.throwOnFailure(r6)
                kotlin.Result r6 = (kotlin.Result) r6
                r6.getValue()
                goto L50
            L17:
                java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
                java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
                r5.<init>(r6)
                throw r5
            L1f:
                kotlin.ResultKt.throwOnFailure(r6)
                goto L3a
            L23:
                kotlin.ResultKt.throwOnFailure(r6)
                com.example.viewmodel.RadinViewModel r6 = com.example.viewmodel.RadinViewModel.this
                com.example.data.local.CustomPersonalityDao r6 = com.example.viewmodel.RadinViewModel.access$getCustomPersonalityDao$p(r6)
                java.lang.String r1 = r5.$id
                r4 = r5
                kotlin.coroutines.Continuation r4 = (kotlin.coroutines.Continuation) r4
                r5.label = r3
                java.lang.Object r6 = r6.deleteById(r1, r4)
                if (r6 != r0) goto L3a
                goto L4f
            L3a:
                com.example.viewmodel.RadinViewModel r6 = com.example.viewmodel.RadinViewModel.this
                com.example.data.remote.RadinSubscriptionRepository r6 = r6.getSubRepo()
                java.lang.String r1 = r5.$id
                boolean r3 = r5.$isGlobalAdmin
                r4 = r5
                kotlin.coroutines.Continuation r4 = (kotlin.coroutines.Continuation) r4
                r5.label = r2
                java.lang.Object r6 = r6.m8662deletePersonalityDoc0E7RQCE(r1, r3, r4)
                if (r6 != r0) goto L50
            L4f:
                return r0
            L50:
                com.example.viewmodel.RadinViewModel r6 = com.example.viewmodel.RadinViewModel.this
                kotlinx.coroutines.flow.StateFlow r6 = r6.getActivePersonality()
                java.lang.Object r6 = r6.getValue()
                com.example.data.model.RadinPersonality r6 = (com.example.data.model.RadinPersonality) r6
                java.lang.String r6 = r6.getId()
                java.lang.String r0 = r5.$id
                boolean r6 = kotlin.jvm.internal.Intrinsics.areEqual(r6, r0)
                if (r6 == 0) goto L6f
                com.example.viewmodel.RadinViewModel r6 = com.example.viewmodel.RadinViewModel.this
                java.lang.String r0 = "radin_default"
                r6.selectPersonality(r0)
            L6f:
                com.example.viewmodel.RadinViewModel r5 = com.example.viewmodel.RadinViewModel.this
                kotlinx.coroutines.flow.StateFlow r6 = r5.getSettings()
                java.lang.Object r6 = r6.getValue()
                com.example.data.local.RadinSettings r6 = (com.example.data.local.RadinSettings) r6
                java.lang.String r6 = r6.getLanguage()
                java.lang.String r0 = "fa"
                boolean r6 = kotlin.jvm.internal.Intrinsics.areEqual(r6, r0)
                if (r6 == 0) goto L8a
                java.lang.String r6 = "شخصیت حذف شد"
                goto L8c
            L8a:
                java.lang.String r6 = "Personality deleted"
            L8c:
                r5.showToast(r6)
                kotlin.Unit r5 = kotlin.Unit.INSTANCE
                return r5
            */
            throw new UnsupportedOperationException("Method not decompiled: com.example.viewmodel.RadinViewModel.C05221.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    public static /* synthetic */ void deleteCustomPersonality$default(RadinViewModel radinViewModel, String str, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            z = false;
        }
        radinViewModel.deleteCustomPersonality(str, z);
    }

    public final void deleteCustomPersonality(String id, boolean isGlobalAdmin) {
        Intrinsics.checkNotNullParameter(id, "id");
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new C05221(id, isGlobalAdmin, null), 3, null);
    }

    /* JADX INFO: renamed from: com.example.viewmodel.RadinViewModel$adminUpdateUser$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: RadinViewModel.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 4, 0}, xi = 1328)
    @DebugMetadata(c = "com.example.viewmodel.RadinViewModel$adminUpdateUser$1", f = "RadinViewModel.kt", i = {}, l = {1391}, m = "invokeSuspend", n = {}, nl = {1392}, s = {}, v = 2)
    static final class C05121 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $plan;
        final /* synthetic */ boolean $resetCooldowns;
        final /* synthetic */ String $role;
        final /* synthetic */ String $targetUserId;
        final /* synthetic */ long $trialExtendedDays;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C05121(String str, String str2, String str3, long j, boolean z, Continuation<? super C05121> continuation) {
            super(2, continuation);
            this.$targetUserId = str;
            this.$role = str2;
            this.$plan = str3;
            this.$trialExtendedDays = j;
            this.$resetCooldowns = z;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return RadinViewModel.this.new C05121(this.$targetUserId, this.$role, this.$plan, this.$trialExtendedDays, this.$resetCooldowns, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C05121) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM8661adminUpdateSubscriptionhUnOzRk;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                this.label = 1;
                objM8661adminUpdateSubscriptionhUnOzRk = RadinViewModel.this.getSubRepo().m8661adminUpdateSubscriptionhUnOzRk(this.$targetUserId, this.$role, this.$plan, this.$trialExtendedDays, this.$resetCooldowns, this);
                if (objM8661adminUpdateSubscriptionhUnOzRk == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                objM8661adminUpdateSubscriptionhUnOzRk = ((Result) obj).getValue();
            }
            RadinViewModel radinViewModel = RadinViewModel.this;
            if (Result.m9352isSuccessimpl(objM8661adminUpdateSubscriptionhUnOzRk)) {
                radinViewModel.showToast(Intrinsics.areEqual(radinViewModel.getSettings().getValue().getLanguage(), "fa") ? "حساب کاربر به\u200cروزرسانی شد" : "User updated");
            }
            RadinViewModel radinViewModel2 = RadinViewModel.this;
            Throwable thM9348exceptionOrNullimpl = Result.m9348exceptionOrNullimpl(objM8661adminUpdateSubscriptionhUnOzRk);
            if (thM9348exceptionOrNullimpl != null) {
                String localizedMessage = thM9348exceptionOrNullimpl.getLocalizedMessage();
                if (localizedMessage == null) {
                    localizedMessage = "Update failed";
                }
                radinViewModel2.showToast(localizedMessage);
            }
            return Unit.INSTANCE;
        }
    }

    public final void adminUpdateUser(String targetUserId, String role, String plan, long trialExtendedDays, boolean resetCooldowns) {
        Intrinsics.checkNotNullParameter(targetUserId, "targetUserId");
        Intrinsics.checkNotNullParameter(role, "role");
        Intrinsics.checkNotNullParameter(plan, "plan");
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new C05121(targetUserId, role, plan, trialExtendedDays, resetCooldowns, null), 3, null);
    }

    /* JADX INFO: renamed from: com.example.viewmodel.RadinViewModel$adminSaveSystemConfig$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: RadinViewModel.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 4, 0}, xi = 1328)
    @DebugMetadata(c = "com.example.viewmodel.RadinViewModel$adminSaveSystemConfig$1", f = "RadinViewModel.kt", i = {}, l = {1399}, m = "invokeSuspend", n = {}, nl = {1400}, s = {}, v = 2)
    static final class C05101 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ CloudSystemConfig $config;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C05101(CloudSystemConfig cloudSystemConfig, Continuation<? super C05101> continuation) {
            super(2, continuation);
            this.$config = cloudSystemConfig;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return RadinViewModel.this.new C05101(this.$config, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C05101) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM8659adminSaveConfiggIAlus;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                this.label = 1;
                objM8659adminSaveConfiggIAlus = RadinViewModel.this.getSubRepo().m8659adminSaveConfiggIAlus(this.$config, this);
                if (objM8659adminSaveConfiggIAlus == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                objM8659adminSaveConfiggIAlus = ((Result) obj).getValue();
            }
            RadinViewModel radinViewModel = RadinViewModel.this;
            if (Result.m9352isSuccessimpl(objM8659adminSaveConfiggIAlus)) {
                radinViewModel.showToast(Intrinsics.areEqual(radinViewModel.getSettings().getValue().getLanguage(), "fa") ? "تنظیمات مدل و سهمیه ذخیره شد" : "Model & quota settings saved");
            }
            RadinViewModel radinViewModel2 = RadinViewModel.this;
            Throwable thM9348exceptionOrNullimpl = Result.m9348exceptionOrNullimpl(objM8659adminSaveConfiggIAlus);
            if (thM9348exceptionOrNullimpl != null) {
                String localizedMessage = thM9348exceptionOrNullimpl.getLocalizedMessage();
                if (localizedMessage == null) {
                    localizedMessage = "Config save failed";
                }
                radinViewModel2.showToast(localizedMessage);
            }
            return Unit.INSTANCE;
        }
    }

    public final void adminSaveSystemConfig(CloudSystemConfig config) {
        Intrinsics.checkNotNullParameter(config, "config");
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new C05101(config, null), 3, null);
    }

    /* JADX INFO: renamed from: com.example.viewmodel.RadinViewModel$adminCreateReferral$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: RadinViewModel.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 4, 0}, xi = 1328)
    @DebugMetadata(c = "com.example.viewmodel.RadinViewModel$adminCreateReferral$1", f = "RadinViewModel.kt", i = {}, l = {1413}, m = "invokeSuspend", n = {}, nl = {1414}, s = {}, v = 2)
    static final class C05071 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $grantsPlan;
        final /* synthetic */ String $grantsRole;
        final /* synthetic */ String $label;
        final /* synthetic */ long $maxUses;
        final /* synthetic */ String $rawCode;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C05071(String str, String str2, String str3, String str4, long j, Continuation<? super C05071> continuation) {
            super(2, continuation);
            this.$rawCode = str;
            this.$label = str2;
            this.$grantsRole = str3;
            this.$grantsPlan = str4;
            this.$maxUses = j;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return RadinViewModel.this.new C05071(this.$rawCode, this.$label, this.$grantsRole, this.$grantsPlan, this.$maxUses, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C05071) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM8656adminCreateReferralCodehUnOzRk;
            StringBuilder sbAppend;
            String str;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                this.label = 1;
                objM8656adminCreateReferralCodehUnOzRk = RadinViewModel.this.getSubRepo().m8656adminCreateReferralCodehUnOzRk(this.$rawCode, this.$label, this.$grantsRole, this.$grantsPlan, this.$maxUses, this);
                if (objM8656adminCreateReferralCodehUnOzRk == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                objM8656adminCreateReferralCodehUnOzRk = ((Result) obj).getValue();
            }
            RadinViewModel radinViewModel = RadinViewModel.this;
            if (Result.m9352isSuccessimpl(objM8656adminCreateReferralCodehUnOzRk)) {
                String str2 = (String) objM8656adminCreateReferralCodehUnOzRk;
                if (Intrinsics.areEqual(radinViewModel.getSettings().getValue().getLanguage(), "fa")) {
                    sbAppend = new StringBuilder("کد معرف (").append(str2);
                    str = ") با هش امن ساخته شد";
                } else {
                    sbAppend = new StringBuilder("Referral code (").append(str2);
                    str = ") created securely";
                }
                radinViewModel.showToast(sbAppend.append(str).toString());
            }
            RadinViewModel radinViewModel2 = RadinViewModel.this;
            Throwable thM9348exceptionOrNullimpl = Result.m9348exceptionOrNullimpl(objM8656adminCreateReferralCodehUnOzRk);
            if (thM9348exceptionOrNullimpl != null) {
                String localizedMessage = thM9348exceptionOrNullimpl.getLocalizedMessage();
                if (localizedMessage == null) {
                    localizedMessage = "Failed to create code";
                }
                radinViewModel2.showToast(localizedMessage);
            }
            return Unit.INSTANCE;
        }
    }

    public final void adminCreateReferral(String rawCode, String label, String grantsRole, String grantsPlan, long maxUses) {
        Intrinsics.checkNotNullParameter(rawCode, "rawCode");
        Intrinsics.checkNotNullParameter(label, "label");
        Intrinsics.checkNotNullParameter(grantsRole, "grantsRole");
        Intrinsics.checkNotNullParameter(grantsPlan, "grantsPlan");
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new C05071(rawCode, label, grantsRole, grantsPlan, maxUses, null), 3, null);
    }

    /* JADX INFO: renamed from: com.example.viewmodel.RadinViewModel$adminToggleReferral$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: RadinViewModel.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 4, 0}, xi = 1328)
    @DebugMetadata(c = "com.example.viewmodel.RadinViewModel$adminToggleReferral$1", f = "RadinViewModel.kt", i = {}, l = {1420}, m = "invokeSuspend", n = {}, nl = {-1}, s = {}, v = 2)
    static final class C05111 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ boolean $active;
        final /* synthetic */ String $codeHash;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C05111(String str, boolean z, Continuation<? super C05111> continuation) {
            super(2, continuation);
            this.$codeHash = str;
            this.$active = z;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return RadinViewModel.this.new C05111(this.$codeHash, this.$active, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C05111) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                this.label = 1;
                if (RadinViewModel.this.getSubRepo().m8660adminToggleReferralCode0E7RQCE(this.$codeHash, this.$active, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                ((Result) obj).getValue();
            }
            return Unit.INSTANCE;
        }
    }

    public final void adminToggleReferral(String codeHash, boolean active) {
        Intrinsics.checkNotNullParameter(codeHash, "codeHash");
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new C05111(codeHash, active, null), 3, null);
    }

    /* JADX INFO: renamed from: com.example.viewmodel.RadinViewModel$adminDeleteReferral$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: RadinViewModel.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 4, 0}, xi = 1328)
    @DebugMetadata(c = "com.example.viewmodel.RadinViewModel$adminDeleteReferral$1", f = "RadinViewModel.kt", i = {}, l = {1424}, m = "invokeSuspend", n = {}, nl = {-1}, s = {}, v = 2)
    static final class C05091 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $codeHash;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C05091(String str, Continuation<? super C05091> continuation) {
            super(2, continuation);
            this.$codeHash = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return RadinViewModel.this.new C05091(this.$codeHash, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C05091) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                this.label = 1;
                if (RadinViewModel.this.getSubRepo().m8657adminDeleteReferralCodegIAlus(this.$codeHash, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                ((Result) obj).getValue();
            }
            return Unit.INSTANCE;
        }
    }

    public final void adminDeleteReferral(String codeHash) {
        Intrinsics.checkNotNullParameter(codeHash, "codeHash");
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new C05091(codeHash, null), 3, null);
    }

    /* JADX INFO: renamed from: com.example.viewmodel.RadinViewModel$adminDeleteLog$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: RadinViewModel.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 4, 0}, xi = 1328)
    @DebugMetadata(c = "com.example.viewmodel.RadinViewModel$adminDeleteLog$1", f = "RadinViewModel.kt", i = {}, l = {1428}, m = "invokeSuspend", n = {}, nl = {-1}, s = {}, v = 2)
    static final class C05081 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $logId;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C05081(String str, Continuation<? super C05081> continuation) {
            super(2, continuation);
            this.$logId = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return RadinViewModel.this.new C05081(this.$logId, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C05081) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                this.label = 1;
                if (RadinViewModel.this.getSubRepo().m8658adminDeleteServiceLoggIAlus(this.$logId, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                ((Result) obj).getValue();
            }
            return Unit.INSTANCE;
        }
    }

    public final void adminDeleteLog(String logId) {
        Intrinsics.checkNotNullParameter(logId, "logId");
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new C05081(logId, null), 3, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final DualModelQuotaSnapshot computeQuotaSnapshot(CloudSubscription sub, CloudSystemConfig cfg, int preferredSlot, long serverNowMs) {
        Date date;
        Date date2;
        Date date3;
        int iCoerceAtLeast = RangesKt.coerceAtLeast((int) cfg.getCooldownHours(), 1);
        long jCoerceAtLeast = RangesKt.coerceAtLeast(cfg.getTrialDays(), 1L);
        if (sub == null) {
            return new DualModelQuotaSnapshot(cfg.getModel1Id(), cfg.getModel1Name(), 0, (int) cfg.getModel1QuotaLimit(), null, 0L, cfg.getModel2Id(), cfg.getModel2Name(), 0, (int) cfg.getModel2QuotaLimit(), null, 0L, preferredSlot, false, 0L, 0L, 0L, false, false, false, iCoerceAtLeast, 0, 3140916, null);
        }
        Timestamp trialStartedAt = sub.getTrialStartedAt();
        long time = (trialStartedAt == null || (date3 = trialStartedAt.toDate()) == null) ? serverNowMs : date3.getTime();
        long trialExtendedDays = time + ((jCoerceAtLeast + sub.getTrialExtendedDays()) * 86400000);
        long jCoerceAtLeast2 = RangesKt.coerceAtLeast(trialExtendedDays - serverNowMs, 0L);
        boolean z = sub.isUnlimited() || (Intrinsics.areEqual(sub.getPlan(), "trial") && jCoerceAtLeast2 > 0);
        Timestamp model1CooldownUntil = sub.getModel1CooldownUntil();
        long time2 = (model1CooldownUntil == null || (date2 = model1CooldownUntil.toDate()) == null) ? 0L : date2.getTime();
        long j = (sub.isUnlimited() || time2 <= serverNowMs) ? 0L : time2 - serverNowMs;
        ModelSlotStatus modelSlotStatus = j > 0 ? ModelSlotStatus.COOLDOWN : ModelSlotStatus.AVAILABLE;
        Timestamp model2CooldownUntil = sub.getModel2CooldownUntil();
        long time3 = (model2CooldownUntil == null || (date = model2CooldownUntil.toDate()) == null) ? 0L : date.getTime();
        long j2 = (sub.isUnlimited() || time3 <= serverNowMs) ? 0L : time3 - serverNowMs;
        return new DualModelQuotaSnapshot(cfg.getModel1Id(), cfg.getModel1Name(), (time2 > 0 && j == 0 && sub.getModel1Used() == 0) ? 0 : (int) sub.getModel1Used(), (int) cfg.getModel1QuotaLimit(), modelSlotStatus, j, cfg.getModel2Id(), cfg.getModel2Name(), (time3 > 0 && j2 == 0 && sub.getModel2Used() == 0) ? 0 : (int) sub.getModel2Used(), (int) cfg.getModel2QuotaLimit(), j2 > 0 ? ModelSlotStatus.COOLDOWN : ModelSlotStatus.AVAILABLE, j2, preferredSlot, z, time, trialExtendedDays, jCoerceAtLeast2, sub.isUnlimited(), sub.isAdmin(), sub.isSuspended(), iCoerceAtLeast, (int) sub.getTotalMessagesUsed());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final RadinPersonality toDomain(CustomPersonalityEntity customPersonalityEntity) {
        return new RadinPersonality(customPersonalityEntity.getId(), customPersonalityEntity.getName(), customPersonalityEntity.getNameFa(), customPersonalityEntity.getShortDesc(), customPersonalityEntity.getShortDesc(), customPersonalityEntity.getCategory(), customPersonalityEntity.getTone(), customPersonalityEntity.getResponseLength(), customPersonalityEntity.getFormality(), customPersonalityEntity.getWritingStyle(), customPersonalityEntity.getSystemPrompt(), customPersonalityEntity.getLanguagePref(), customPersonalityEntity.getColorHex(), customPersonalityEntity.getSecondaryColorHex(), customPersonalityEntity.getIconKey(), !customPersonalityEntity.isGlobalAdmin(), customPersonalityEntity.isGlobalAdmin());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final CustomPersonalityEntity toEntity(CloudPersonality cloudPersonality, boolean z, String str) {
        Date date;
        Date date2;
        String id = cloudPersonality.getId();
        if (StringsKt.isBlank(id)) {
            id = UUID.randomUUID().toString();
            Intrinsics.checkNotNullExpressionValue(id, "toString(...)");
        }
        String str2 = id;
        String userId = cloudPersonality.getUserId();
        if (StringsKt.isBlank(userId)) {
            userId = str;
        }
        String str3 = userId;
        String name = cloudPersonality.getName();
        String nameFa = cloudPersonality.getNameFa();
        if (nameFa == null) {
            nameFa = "";
        }
        String name2 = nameFa;
        if (StringsKt.isBlank(name2)) {
            name2 = cloudPersonality.getName();
        }
        String str4 = name2;
        String shortDesc = cloudPersonality.getShortDesc();
        String category = cloudPersonality.getCategory();
        String tone = cloudPersonality.getTone();
        String responseLength = cloudPersonality.getResponseLength();
        int iCoerceIn = RangesKt.coerceIn((int) cloudPersonality.getFormality(), 1, 5);
        String writingStyle = cloudPersonality.getWritingStyle();
        String systemPrompt = cloudPersonality.getSystemPrompt();
        String languagePref = cloudPersonality.getLanguagePref();
        String colorHex = cloudPersonality.getColorHex();
        String secondaryColorHex = cloudPersonality.getSecondaryColorHex();
        if (secondaryColorHex == null) {
            secondaryColorHex = "#1E6FFF";
        }
        String str5 = secondaryColorHex;
        String iconKey = cloudPersonality.getIconKey();
        Timestamp createdAt = cloudPersonality.getCreatedAt();
        long jCurrentTimeMillis = (createdAt == null || (date2 = createdAt.toDate()) == null) ? System.currentTimeMillis() : date2.getTime();
        Timestamp updatedAt = cloudPersonality.getUpdatedAt();
        return new CustomPersonalityEntity(str2, str3, name, str4, shortDesc, category, tone, responseLength, iCoerceIn, writingStyle, systemPrompt, languagePref, colorHex, str5, iconKey, z, jCurrentTimeMillis, (updatedAt == null || (date = updatedAt.toDate()) == null) ? System.currentTimeMillis() : date.getTime());
    }

    @Override // androidx.lifecycle.ViewModel
    protected void onCleared() {
        super.onCleared();
        this.tts.shutdown();
    }

    /* JADX INFO: compiled from: RadinViewModel.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J2\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\t2\b\u0010\u000b\u001a\u0004\u0018\u00010\t2\b\u0010\f\u001a\u0004\u0018\u00010\t¨\u0006\r"}, d2 = {"Lcom/example/viewmodel/RadinViewModel$Companion;", "", "<init>", "()V", "provideFactory", "Landroidx/lifecycle/ViewModelProvider$Factory;", "context", "Landroid/content/Context;", "userId", "", "displayName", "email", "photoUrl", "app"}, k = 1, mv = {2, 4, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final RadinViewModel provideFactory$lambda$0$0(Context context, String str, String str2, String str3, String str4, CreationExtras initializer) {
            Intrinsics.checkNotNullParameter(initializer, "$this$initializer");
            Context applicationContext = context.getApplicationContext();
            Intrinsics.checkNotNull(applicationContext);
            return new RadinViewModel(applicationContext, str, str2, str3, str4, RadinDatabase.INSTANCE.getInstance(applicationContext), new SettingsPreferences(applicationContext), new RadinCloudRepository(applicationContext), new RadinSubscriptionRepository(applicationContext), new GeminiEngine(), new TtsController(applicationContext));
        }

        public final ViewModelProvider.Factory provideFactory(final Context context, final String userId, final String displayName, final String email, final String photoUrl) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(userId, "userId");
            Intrinsics.checkNotNullParameter(displayName, "displayName");
            InitializerViewModelFactoryBuilder initializerViewModelFactoryBuilder = new InitializerViewModelFactoryBuilder();
            initializerViewModelFactoryBuilder.addInitializer(Reflection.getOrCreateKotlinClass(RadinViewModel.class), new Function1() { // from class: com.example.viewmodel.RadinViewModel$Companion$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return RadinViewModel.Companion.provideFactory$lambda$0$0(context, userId, displayName, email, photoUrl, (CreationExtras) obj);
                }
            });
            return initializerViewModelFactoryBuilder.build();
        }
    }
}
