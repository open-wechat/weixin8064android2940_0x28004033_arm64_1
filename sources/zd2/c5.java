package zd2;

import com.tencent.mm.protocal.protobuf.FinderJumpInfo;
import java.util.regex.Pattern;
import wq4.by1;
import wq4.l35;
import wq4.ns1;

/* loaded from: classes3.dex */
public final class c5 extends e {

    /* renamed from: f */
    public double f443639f;

    /* renamed from: g */
    public by1 f443640g;

    /* renamed from: h */
    public FinderJumpInfo f443641h;

    /* renamed from: i */
    public FinderJumpInfo f443642i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c5(tb2.e liveContext) {
        super(liveContext);
        kotlin.jvm.internal.o.g(liveContext, "liveContext");
    }

    public final void A3() {
        l35 l35Var = ((d4) business(d4.class)).T.f405538g;
        if (l35Var == null) {
            Pattern pattern = ah0.v.f3296a;
        } else if (l35Var.f403720f == 0 || l35Var.f403718d == 0) {
            ((d4) business(d4.class)).T.f405538g = null;
            Pattern pattern2 = ah0.v.f3296a;
            com.tencent.mm.sdk.platformtools.m2.j("LivePayMicSlice", "checkPaySettingValid reset", null);
        }
    }

    public final void B3(ns1 micInfo) {
        kotlin.jvm.internal.o.g(micInfo, "micInfo");
        by1 by1Var = (by1) micInfo.getCustom(18);
        if (by1Var != null) {
            this.f443640g = by1Var;
        }
        if (!(micInfo.getDouble(19) == 0.0d)) {
            this.f443639f = micInfo.getDouble(19);
        }
        FinderJumpInfo finderJumpInfo = (FinderJumpInfo) micInfo.getCustom(20);
        if (finderJumpInfo != null) {
            this.f443641h = finderJumpInfo;
        }
        FinderJumpInfo finderJumpInfo2 = (FinderJumpInfo) micInfo.getCustom(22);
        if (finderJumpInfo2 != null) {
            this.f443642i = finderJumpInfo2;
        }
    }
}
