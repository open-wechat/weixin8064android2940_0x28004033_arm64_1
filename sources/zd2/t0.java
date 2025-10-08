package zd2;

import java.util.LinkedList;
import java.util.List;
import wq4.hz1;

/* loaded from: classes3.dex */
public final class t0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ v0 f444077d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ LinkedList f444078e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ boolean f444079f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t0(v0 v0Var, LinkedList linkedList, boolean z16) {
        super(0);
        this.f444077d = v0Var;
        this.f444078e = linkedList;
        this.f444079f = z16;
    }

    @Override // di5.a
    public Object invoke() {
        v0 v0Var = this.f444077d;
        v0Var.W3.clear();
        LinkedList linkedList = this.f444078e;
        List list = v0Var.W3;
        list.addAll(linkedList);
        StringBuilder sb6 = new StringBuilder("printRedPacketInfoList(reset,fromJoinLive:" + this.f444079f + ")\uff1a");
        if (list != null) {
            int i16 = 0;
            for (Object obj : list) {
                int i17 = i16 + 1;
                if (i16 < 0) {
                    ph5.c0.p();
                    throw null;
                }
                sb6.append("index:" + i16 + ',' + ((hz1) obj) + "};");
                i16 = i17;
            }
        }
        com.tencent.mm.sdk.platformtools.m2.j(v0Var.f444143f, sb6.toString(), null);
        return oh5.f0.f319900a;
    }
}
