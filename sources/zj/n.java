package zj;

import android.content.Context;
import bv4.w;
import c70.d3;
import c70.e3;
import c70.f3;
import com.tencent.matrix.lifecycle.owners.ProcessUIStartedStateOwner;
import com.tencent.mm.feature.performance.adpf.IAdpfState;
import com.tencent.mm.feature.performance.adpf.e0;
import com.tencent.mm.feature.performance.adpf.y;
import com.tencent.mm.sdk.platformtools.a3;

@cv4.b
/* loaded from: classes10.dex */
public final class n extends w implements f3 {

    /* renamed from: d */
    public static final l f445165d = new l(null);

    /* renamed from: e */
    public static final oh5.g f445166e = oh5.h.a(i.f445162d);

    /* renamed from: f */
    public static final oh5.g f445167f = oh5.h.a(k.f445164d);

    /* renamed from: g */
    public static final oh5.g f445168g = oh5.h.a(j.f445163d);

    public void aa(String moduleName, boolean z16) {
        kotlin.jvm.internal.o.g(moduleName, "moduleName");
        l lVar = f445165d;
        synchronized (l.b(lVar)) {
            for (d3 d3Var : l.b(lVar)) {
                if (z16) {
                    y yVar = (y) d3Var;
                    yVar.getClass();
                    if (kotlin.jvm.internal.o.b(moduleName, "FinderLive")) {
                        ((IAdpfState.IMutableAdpfState) ((oh5.n) yVar.f63568a).getValue()).turnOnSync();
                    } else if (kotlin.jvm.internal.o.b(moduleName, "FinderLiveAnchor")) {
                        ((IAdpfState.IMutableAdpfState) ((oh5.n) yVar.f63569b).getValue()).turnOnSync();
                    }
                } else {
                    y yVar2 = (y) d3Var;
                    yVar2.getClass();
                    if (kotlin.jvm.internal.o.b(moduleName, "FinderLive")) {
                        ((IAdpfState.IMutableAdpfState) ((oh5.n) yVar2.f63568a).getValue()).turnOffSync();
                    } else if (kotlin.jvm.internal.o.b(moduleName, "FinderLiveAnchor")) {
                        ((IAdpfState.IMutableAdpfState) ((oh5.n) yVar2.f63569b).getValue()).turnOffSync();
                    }
                }
            }
        }
    }

    public void da(String activityName, boolean z16) {
        kotlin.jvm.internal.o.g(activityName, "activityName");
        l lVar = f445165d;
        synchronized (l.c(lVar)) {
            for (e3 e3Var : l.c(lVar)) {
                if (z16) {
                    e0 e0Var = (e0) e3Var;
                    e0Var.getClass();
                    e0Var.a();
                } else {
                    e0 e0Var2 = (e0) e3Var;
                    e0Var2.getClass();
                    e0Var2.a();
                }
            }
        }
    }

    @Override // bv4.w
    public void onCreate(Context context) {
        kotlin.jvm.internal.o.g(context, "context");
        if (a3.m()) {
            ProcessUIStartedStateOwner.INSTANCE.addLifecycleCallback(new m());
        }
    }
}
