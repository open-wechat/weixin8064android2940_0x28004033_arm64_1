package zd2;

import com.tencent.mm.plugin.finder.live.infrastructure.livedata.LiveMutableData;
import java.util.LinkedList;
import wq4.cf1;
import wq4.gl4;
import wq4.q02;

/* loaded from: classes.dex */
public final class q5 extends e {

    /* renamed from: f, reason: collision with root package name */
    public final LiveMutableData f444021f;

    /* renamed from: g, reason: collision with root package name */
    public float f444022g;

    /* renamed from: h, reason: collision with root package name */
    public float f444023h;

    /* renamed from: i, reason: collision with root package name */
    public q02 f444024i;

    /* renamed from: m, reason: collision with root package name */
    public xd2.j f444025m;

    /* renamed from: n, reason: collision with root package name */
    public final LiveMutableData f444026n;

    /* renamed from: o, reason: collision with root package name */
    public long f444027o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q5(tb2.e liveContext) {
        super(liveContext);
        kotlin.jvm.internal.o.g(liveContext, "liveContext");
        this.f444021f = new LiveMutableData();
        this.f444026n = new LiveMutableData();
    }

    public final void A3(q02 q02Var) {
        String string;
        String string2;
        LinkedList list;
        LinkedList list2;
        StringBuilder sb6 = new StringBuilder("restrictConsume defaultQuotas: ");
        if (q02Var == null || (list2 = q02Var.getList(1)) == null) {
            string = null;
        } else {
            StringBuilder sb7 = new StringBuilder();
            int i16 = 0;
            for (Object obj : list2) {
                int i17 = i16 + 1;
                if (i16 < 0) {
                    ph5.c0.p();
                    throw null;
                }
                gl4 gl4Var = (gl4) obj;
                sb7.append("index: " + i16 + " threshold: " + gl4Var.getLong(0) + " needFace: " + gl4Var.getBoolean(1) + " ;");
                i16 = i17;
            }
            string = sb7.toString();
            kotlin.jvm.internal.o.f(string, "toString(...)");
        }
        sb6.append(string);
        sb6.append(" \nhistoryQuotas: ");
        if (q02Var == null || (list = q02Var.getList(4)) == null) {
            string2 = null;
        } else {
            StringBuilder sb8 = new StringBuilder();
            int i18 = 0;
            for (Object obj2 : list) {
                int i19 = i18 + 1;
                if (i18 < 0) {
                    ph5.c0.p();
                    throw null;
                }
                sb8.append("index: " + i18 + " history_quota_amount: " + ((cf1) obj2).getLong(0) + " ;");
                i18 = i19;
            }
            string2 = sb8.toString();
            kotlin.jvm.internal.o.f(string2, "toString(...)");
        }
        sb6.append(string2);
        com.tencent.mm.sdk.platformtools.m2.j("LiveRestrictConsumeSlice", sb6.toString(), null);
        this.f444024i = q02Var;
    }

    public final void B3(float f16) {
        com.tencent.mm.sdk.platformtools.m2.j("LiveRestrictConsumeSlice", "updateConsumeBalanceCNY giftCNY: " + f16 + " curConsumeBalanceCNY: " + this.f444022g + " curHistoryConsumeBalanceCNY: " + this.f444023h, null);
        float f17 = this.f444022g + f16;
        this.f444022g = f17;
        this.f444022g = ((float) fi5.d.b(f17 * ((float) 10))) / 10.0f;
        this.f444023h = this.f444023h + f16;
        this.f444023h = fi5.d.b(r0 * r4) / 10.0f;
        com.tencent.mm.sdk.platformtools.m2.j("LiveRestrictConsumeSlice", "updateConsumeBalanceCNY result curConsumeBalanceCNY: " + this.f444022g + " curHistoryConsumeBalanceCNY: " + this.f444023h, null);
    }
}
