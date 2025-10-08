package z15;

import android.content.Intent;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.sdk.platformtools.c4;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.i8;
import com.tencent.mm.storage.k8;
import k43.y;
import nt0.n8;
import rd5.t0;
import sn0.f0;
import sn0.g0;

/* loaded from: classes3.dex */
public final class a extends k43.k implements o43.b {

    /* renamed from: d, reason: collision with root package name */
    public q f441086d;

    /* renamed from: e, reason: collision with root package name */
    public String f441087e;

    /* renamed from: f, reason: collision with root package name */
    public String f441088f;

    /* renamed from: g, reason: collision with root package name */
    public long f441089g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
    }

    @Override // o43.b
    public boolean x(Intent intent, o43.a listener) {
        kotlin.jvm.internal.o.g(intent, "intent");
        kotlin.jvm.internal.o.g(listener, "listener");
        this.f441089g = intent.getLongExtra("img_gallery_msg_id", 0L);
        this.f441087e = intent.getStringExtra("img_gallery_talker");
        this.f441088f = intent.getStringExtra("img_gallery_chatroom_name");
        long longExtra = intent.getLongExtra("img_gallery_msg_svr_id", 0L);
        m2.j(d05.o.TAG, "fetch msg list with component, msgId=" + this.f441089g + " msgSvrId=" + longExtra + " chatroomName=" + this.f441088f, null);
        if (this.f441089g <= 0 && longExtra == 0) {
            return false;
        }
        String str = this.f441088f;
        String str2 = !(str == null || str.length() == 0) ? this.f441088f : this.f441087e;
        if (str2 == null) {
            return false;
        }
        if (this.f441089g == 0) {
            this.f441089g = ((k8) n8.b().v()).H2(str2, longExtra).getMsgId();
        }
        String str3 = x8.K0(this.f441088f) ? this.f441087e : this.f441088f;
        kotlin.jvm.internal.o.d(str3);
        f0 f0Var = g0.U0;
        i8 i8VarN = f0Var.n(str3, this.f441089g);
        if (i8VarN == null) {
            return false;
        }
        if (i8VarN.getMsgId() <= 0) {
            m2.e(d05.o.TAG, " initView, msgId is invalid, msgId = " + this.f441089g + ", msgSvrId = " + longExtra + ", stack = " + new c4(), null);
            return false;
        }
        q qVar = new q(i8VarN.getMsgId(), str2, false, 0);
        this.f441086d = qVar;
        qVar.f441119g = listener;
        String str4 = qVar.f441117e;
        long j16 = qVar.f441116d;
        i8 i8VarN2 = f0Var.n(str4, j16);
        if (i8VarN2 == null || i8VarN2.getMsgId() == 0) {
            nh5.a.g("MediaGallery.MsgRangeList <init>, currentMsg does not exist, currentMsgId = " + j16 + ", stack = " + new c4(), false);
        }
        if (i8VarN2 != null) {
            qVar.f441120h.add(i8VarN2);
        }
        o43.a aVar = qVar.f441119g;
        if (aVar != null) {
            ((y) aVar).M3(qVar, false);
        }
        q qVar2 = this.f441086d;
        if (qVar2 == null) {
            return true;
        }
        m2.j("MediaGallery.MsgRangeList", "start fetching data, currentMsgId " + qVar2.f441116d, null);
        qVar2.f441118f = k.f441107e;
        ((t0) t0.f344539d).g(new p(qVar2));
        return true;
    }
}
