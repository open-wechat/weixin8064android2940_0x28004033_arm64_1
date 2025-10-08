package yj2;

import android.os.Message;
import android.view.View;
import com.tencent.mm.protocal.protobuf.FinderObject;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.List;
import wq4.ku1;
import wq4.ou1;

/* loaded from: classes3.dex */
public final class o0 extends e {

    /* renamed from: i, reason: collision with root package name */
    public final View f437346i;

    /* renamed from: j, reason: collision with root package name */
    public final tb2.e f437347j;

    /* renamed from: k, reason: collision with root package name */
    public final e0 f437348k;

    /* renamed from: l, reason: collision with root package name */
    public final String f437349l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o0(View bulletView, tb2.e buContext, e0 danmakuConfig) {
        super(bulletView, buContext, danmakuConfig);
        kotlin.jvm.internal.o.g(bulletView, "bulletView");
        kotlin.jvm.internal.o.g(buContext, "buContext");
        kotlin.jvm.internal.o.g(danmakuConfig, "danmakuConfig");
        this.f437346i = bulletView;
        this.f437347j = buContext;
        this.f437348k = danmakuConfig;
        this.f437349l = "ReplayBulletManager";
    }

    @Override // yj2.e, yj2.o
    public void a(int i16) {
        long j16 = i16 * 1000;
        boolean z16 = this.f437301g;
        String str = this.f437349l;
        if (!z16) {
            m2.j(str, "no attach seek seek: timeStamp = " + i16, null);
            m(j16);
            return;
        }
        StringBuilder sb6 = new StringBuilder("seek: timeStamp = ");
        sb6.append(i16);
        sb6.append(",currentTime:");
        sb6.append(this.f437299e);
        sb6.append(", ");
        FinderObject finderObject = ((zd2.v0) this.f437347j.a(zd2.v0.class)).f444180m;
        sb6.append(finderObject != null ? qd2.a.f335566a.x(finderObject, -1) : null);
        m2.j(str, sb6.toString(), null);
        to.w wVar = i().f366092d.L;
        Long lValueOf = Long.valueOf(j16);
        wVar.getClass();
        Message messageObtain = Message.obtain();
        messageObtain.what = 5;
        messageObtain.obj = lValueOf;
        if (wVar.a()) {
            wVar.f366104a.sendMessage(messageObtain);
        }
        m(j16);
        to.l lVar = i().f366092d.f366070i;
        if (lVar != null) {
            lVar.b();
        }
    }

    @Override // yj2.e, yj2.o
    public to.p b() {
        return i();
    }

    @Override // yj2.o
    public void c(List list, String source) {
        kotlin.jvm.internal.o.g(list, "list");
        kotlin.jvm.internal.o.g(source, "source");
        StringBuilder sb6 = new StringBuilder("before addReplayDanmaku, size:");
        to.l lVar = i().f366092d.f366070i;
        sb6.append(lVar != null ? lVar.f366086b.f425682d : 0);
        sb6.append("; add size = ");
        sb6.append(list.size());
        sb6.append(", source = ");
        sb6.append(source);
        sb6.append('!');
        m2.j(this.f437349l, sb6.toString(), null);
        to.p pVarI = i();
        ArrayList<ou1> arrayList = new ArrayList();
        for (Object obj : list) {
            if (obj instanceof ou1) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList(ph5.d0.q(arrayList, 10));
        for (ou1 ou1Var : arrayList) {
            uo.a aVarC = i().c(0, ou1Var);
            vo.a aVar = this.f437348k.f437308c;
            aVarC.f374538p = aVar != null ? aVar.f385207g : 3000;
            aVarC.f374528f = (((ku1) ou1Var.getCustom(0)) != null ? r1.getInteger(17) : 0) * 1000;
            arrayList2.add(aVarC);
        }
        pVarI.a(arrayList2, false);
    }

    @Override // yj2.e, yj2.o
    public void d(List list) {
        super.d(list);
        if (this.f437299e >= 0) {
            i().j(0L);
        }
    }

    @Override // yj2.e, yj2.o
    public void e(float f16, boolean z16) {
        this.f437300f = f16;
        int iA = this.f437348k.a(!z16, f16);
        vo.d.d().f385241a = iA;
        m2.j(this.f437349l, "changeSpeed: duration=" + iA + ", ratio=" + f16 + ", isLandscape=" + z16, null);
        i().g();
    }

    @Override // yj2.e, yj2.o
    public void f(long j16, long j17) {
        if (this.f437301g) {
            FinderObject finderObject = ((zd2.v0) this.f437347j.a(zd2.v0.class)).f444180m;
            if (finderObject != null) {
                qd2.a.f335566a.x(finderObject, -1);
            }
            if (this.f437299e == -1) {
                i().j(j16);
            }
            m(j16);
        }
    }

    @Override // yj2.e, yj2.o
    public void g(List list, long j16, boolean z16) {
        if (!this.f437301g || i().f()) {
            return;
        }
        StringBuilder sb6 = new StringBuilder("restart: timeStamp = ");
        sb6.append(j16);
        sb6.append(", ");
        FinderObject finderObject = ((zd2.v0) this.f437347j.a(zd2.v0.class)).f444180m;
        sb6.append(finderObject != null ? qd2.a.f335566a.x(finderObject, -1) : null);
        m2.j(this.f437349l, sb6.toString(), null);
        if (list != null) {
            c(list, "restart");
        }
        i().j(j16);
        if (z16) {
            i().h(false);
        }
    }

    @Override // yj2.e
    public String j() {
        return this.f437349l;
    }

    @Override // yj2.e, yj2.o
    public void onDetach() {
        super.onDetach();
    }
}
