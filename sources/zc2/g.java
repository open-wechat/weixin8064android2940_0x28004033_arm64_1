package zc2;

import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import com.tencent.mm.plugin.finder.live.controller.base.LiveRoomControllerStore;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import kotlin.jvm.internal.o;
import ph5.n0;
import wq4.v61;
import wq4.w61;
import wq4.z12;
import zd2.v0;

/* loaded from: classes3.dex */
public final class g extends d72.b {

    /* renamed from: m, reason: collision with root package name */
    public final List f443533m;

    /* renamed from: n, reason: collision with root package name */
    public z12 f443534n;

    /* renamed from: o, reason: collision with root package name */
    public ad2.d f443535o;

    /* renamed from: p, reason: collision with root package name */
    public int f443536p;

    /* renamed from: q, reason: collision with root package name */
    public boolean f443537q;

    /* renamed from: r, reason: collision with root package name */
    public final Handler f443538r;

    /* renamed from: s, reason: collision with root package name */
    public final Runnable f443539s;

    /* renamed from: t, reason: collision with root package name */
    public final Runnable f443540t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(LiveRoomControllerStore store) {
        super(store);
        o.g(store, "store");
        List listSynchronizedList = Collections.synchronizedList(new ArrayList());
        o.f(listSynchronizedList, "synchronizedList(...)");
        this.f443533m = listSynchronizedList;
        this.f443538r = new Handler(Looper.getMainLooper());
        this.f443539s = new f(this);
        this.f443540t = new b(this);
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x010c  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0016  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.Object N3(zc2.g r13, kotlin.coroutines.Continuation r14) {
        /*
            Method dump skipped, instructions count: 295
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: zc2.g.N3(zc2.g, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final void O3() {
        if (((v0) business(v0.class)).Q) {
            m2.j("FinderLiveShortcutWordingController", "isAssistant, ignore", null);
            return;
        }
        m2.j("FinderLiveShortcutWordingController", "forceStopAutoLoopingAndClear, curr looping:" + this.f443537q, null);
        if (this.f443537q) {
            synchronized (this.f443533m) {
                this.f443533m.clear();
            }
            Q3();
        }
    }

    public final int P3() {
        int size;
        synchronized (this.f443533m) {
            size = this.f443533m.size();
        }
        return size;
    }

    public final void Q3() {
        if (this.f443537q) {
            this.f443537q = false;
            this.f443536p = -1;
            this.f443535o = null;
            m2.j("FinderLiveShortcutWordingController", "stopAutoLooping", null);
            this.f443538r.removeCallbacks(this.f443539s);
            Bundle bundle = new Bundle();
            ad2.d dVar = this.f443535o;
            bundle.putString("short_cut_wording_expose", dVar != null ? dVar.f2526a : null);
            L3(aj0.b.Y4, bundle);
        }
    }

    public final void R3() {
        if (!this.f443537q) {
            m2.e("FinderLiveShortcutWordingController", "AutoLooping is false, ignore", null);
            return;
        }
        if (P3() == 0) {
            Q3();
            return;
        }
        this.f443536p++;
        if (P3() == 0) {
            this.f443536p = -1;
        } else {
            this.f443536p %= P3();
        }
        synchronized (this.f443533m) {
            ad2.d dVar = (ad2.d) n0.Y(this.f443533m, this.f443536p);
            if (dVar != null) {
                this.f443535o = dVar;
                Bundle bundle = new Bundle();
                ad2.d dVar2 = this.f443535o;
                bundle.putString("short_cut_wording_expose", dVar2 != null ? dVar2.f2526a : null);
                L3(aj0.b.Y4, bundle);
            } else {
                m2.e("FinderLiveShortcutWordingController", "shortcutWording is null, nextTargetIndex:" + this.f443536p + ", length:" + this.f443533m.size(), null);
            }
        }
        this.f443538r.removeCallbacks(this.f443539s);
        Handler handler = this.f443538r;
        Runnable runnable = this.f443539s;
        z12 z12Var = this.f443534n;
        handler.postDelayed(runnable, ((z12Var != null ? z12Var.getInteger(1) : 2) >= 1 ? r2 : 1) * 1000);
    }

    @Override // d72.b, com.tencent.mm.plugin.finder.live.controller.base.LiveRoomController
    public void onLiveDeactivate() {
        super.onLiveDeactivate();
        m2.j("FinderLiveShortcutWordingController", "onLiveDeactivate", null);
        O3();
        this.f443538r.removeCallbacksAndMessages(null);
    }

    @Override // com.tencent.mm.plugin.finder.live.controller.base.LiveRoomController
    public void onLiveStart(v61 v61Var) {
        w61 w61Var;
        super.onLiveStart(v61Var);
        z12 z12Var = (v61Var == null || (w61Var = (w61) v61Var.getCustom(85)) == null) ? null : (z12) w61Var.getCustom(20);
        if (((v0) business(v0.class)).Q) {
            m2.j("FinderLiveShortcutWordingController", "isAssistant, ignore", null);
            return;
        }
        StringBuilder sb6 = new StringBuilder();
        sb6.append(z12Var != null ? Integer.valueOf(z12Var.getInteger(0)) : null);
        sb6.append('_');
        sb6.append(z12Var != null ? Integer.valueOf(z12Var.getInteger(1)) : null);
        sb6.append('_');
        sb6.append(z12Var != null ? Boolean.valueOf(z12Var.getBoolean(2)) : null);
        m2.j("FinderLiveShortcutWordingController", sb6.toString(), null);
        this.f443534n = z12Var;
        if (!(z12Var != null ? z12Var.getBoolean(2) : false)) {
            m2.j("FinderLiveShortcutWordingController", "disable getShortcutWording, ignore", null);
            return;
        }
        Handler handler = this.f443538r;
        Runnable runnable = this.f443540t;
        handler.removeCallbacks(runnable);
        handler.postDelayed(runnable, (this.f443534n != null ? r1.getInteger(0) : 0) * 1000);
    }
}
