package zd2;

import android.content.Context;
import com.tencent.mm.plugin.mmplayer.player.view.MMVideoFrameLayout;
import wq4.d62;

/* loaded from: classes13.dex */
public final class h extends MMVideoFrameLayout {
    public d62 A;
    public long B;
    public long C;

    /* renamed from: t, reason: collision with root package name */
    public di5.p f443809t;

    /* renamed from: u, reason: collision with root package name */
    public di5.a f443810u;

    /* renamed from: v, reason: collision with root package name */
    public di5.p f443811v;

    /* renamed from: w, reason: collision with root package name */
    public di5.p f443812w;

    /* renamed from: x, reason: collision with root package name */
    public di5.a f443813x;

    /* renamed from: y, reason: collision with root package name */
    public di5.a f443814y;

    /* renamed from: z, reason: collision with root package name */
    public di5.a f443815z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(Context context) {
        super(context);
        kotlin.jvm.internal.o.g(context, "context");
    }

    @Override // com.tencent.mm.plugin.mmplayer.player.view.MMVideoFrameLayout
    public void d(String str) {
        di5.a aVar = this.f443815z;
        if (aVar != null) {
            aVar.invoke();
        }
    }

    @Override // com.tencent.mm.plugin.mmplayer.player.view.MMVideoFrameLayout
    public void e() {
        di5.a aVar = this.f443813x;
        if (aVar != null) {
            aVar.invoke();
        }
    }

    public final d62 getCurLiveAdInfo() {
        return this.A;
    }

    public final long getCurStartPlayTime() {
        return this.B;
    }

    public final di5.a getOnFirstFrameRendered() {
        return this.f443810u;
    }

    public final di5.p getOnProgressChange() {
        return this.f443811v;
    }

    public final di5.p getOnStateChange() {
        return this.f443812w;
    }

    public final di5.a getOnVideoBufferingStart() {
        return this.f443815z;
    }

    public final di5.a getOnVideoComplete() {
        return this.f443813x;
    }

    public final di5.a getOnVideoError() {
        return this.f443814y;
    }

    public final di5.p getOnVideoSizeChange() {
        return this.f443809t;
    }

    public final long getVideoTotalTime() {
        return this.C;
    }

    @Override // com.tencent.mm.plugin.mmplayer.player.view.MMVideoFrameLayout
    public void i(j63.o mp5, int i16, int i17) {
        kotlin.jvm.internal.o.g(mp5, "mp");
        super.i(mp5, i16, i17);
        di5.a aVar = this.f443814y;
        if (aVar != null) {
            aVar.invoke();
        }
    }

    @Override // com.tencent.mm.plugin.mmplayer.player.view.MMVideoFrameLayout
    public void j(String invokeSource, int i16) {
        kotlin.jvm.internal.o.g(invokeSource, "invokeSource");
        super.j(invokeSource, i16);
        di5.a aVar = this.f443810u;
        if (aVar != null) {
            aVar.invoke();
        }
    }

    @Override // com.tencent.mm.plugin.mmplayer.player.view.MMVideoFrameLayout
    public void l(j63.o mp5, long j16, long j17) {
        kotlin.jvm.internal.o.g(mp5, "mp");
        di5.p pVar = this.f443811v;
        if (pVar != null) {
            pVar.invoke(Long.valueOf(j16), Long.valueOf(j17));
        }
    }

    @Override // com.tencent.mm.plugin.mmplayer.player.view.MMVideoFrameLayout
    public void n(int i16, int i17) {
        di5.p pVar = this.f443809t;
        if (pVar != null) {
            pVar.invoke(Integer.valueOf(i16), Integer.valueOf(i17));
        }
    }

    public final void setCurLiveAdInfo(d62 d62Var) {
        this.A = d62Var;
    }

    public final void setCurStartPlayTime(long j16) {
        this.B = j16;
    }

    public final void setMute(boolean z16) {
        getPlayer().setOutputMute(z16);
    }

    public final void setOnFirstFrameRendered(di5.a aVar) {
        this.f443810u = aVar;
    }

    public final void setOnProgressChange(di5.p pVar) {
        this.f443811v = pVar;
    }

    public final void setOnStateChange(di5.p pVar) {
        this.f443812w = pVar;
    }

    public final void setOnVideoBufferingStart(di5.a aVar) {
        this.f443815z = aVar;
    }

    public final void setOnVideoComplete(di5.a aVar) {
        this.f443813x = aVar;
    }

    public final void setOnVideoError(di5.a aVar) {
        this.f443814y = aVar;
    }

    public final void setOnVideoSizeChange(di5.p pVar) {
        this.f443809t = pVar;
    }

    public final void setVideoTotalTime(long j16) {
        this.C = j16;
    }

    @Override // com.tencent.mm.plugin.mmplayer.player.view.MMVideoFrameLayout
    public void t() {
        super.t();
        this.f443809t = null;
        this.f443810u = null;
        this.f443811v = null;
        this.f443812w = null;
        this.f443813x = null;
        this.f443814y = null;
        this.f443815z = null;
    }

    public final boolean u(d62 d62Var, long j16, di5.a onCreateView) {
        kotlin.jvm.internal.o.g(onCreateView, "onCreateView");
        if (d62Var == null) {
            com.tencent.mm.sdk.platformtools.m2.s("LiveAdVideoSlice", "loadVideo return for loadVideo:" + d62Var, null);
            return false;
        }
        String string = d62Var.getString(3);
        if (string == null) {
            string = "";
        }
        if (string.length() == 0) {
            com.tencent.mm.sdk.platformtools.m2.s("LiveAdVideoSlice", "loadVideo return for url:".concat(string), null);
            return false;
        }
        com.tencent.mm.sdk.platformtools.m2.j("LiveAdVideoSlice", "loadVideo start play startPositionMs:" + j16 + " duration:" + d62Var.getLong(2) + " url:" + string, null);
        j63.q qVar = new j63.q();
        char[] cArr = com.tencent.mm.sdk.platformtools.z2.f182641a;
        String strB = com.tencent.mm.sdk.platformtools.z2.b(string.getBytes());
        String strA = kt0.a.f294009a.a("", strB, string);
        o63.c cVar = o63.d.f316884d;
        kotlin.jvm.internal.o.d(strB);
        o63.b dVar = new o63.d(strB, string, cVar.a(strB, string, strA));
        qVar.d(dVar, ((na0.z) ((oa0.s) bv4.n0.c(oa0.s.class))).fa(qVar, dVar, strB, strB));
        onCreateView.invoke();
        this.A = d62Var;
        a(qVar, dVar);
        MMVideoFrameLayout.p(this, true, 0, 0, 0, 0, null, 62, null);
        MMVideoFrameLayout.r(this, null, j16, 1, null);
        return true;
    }
}
