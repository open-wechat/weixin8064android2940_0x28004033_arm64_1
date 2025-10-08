package zd2;

import java.util.LinkedList;
import java.util.List;

/* loaded from: classes3.dex */
public final class s0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ v0 f444064d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ LinkedList f444065e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s0(v0 v0Var, LinkedList linkedList) {
        super(0);
        this.f444064d = v0Var;
        this.f444065e = linkedList;
    }

    @Override // di5.a
    public Object invoke() {
        v0 v0Var = this.f444064d;
        v0Var.Y3.clear();
        LinkedList linkedList = this.f444065e;
        List list = v0Var.Y3;
        list.addAll(linkedList);
        int i16 = v0Var.X3 + 1;
        v0Var.X3 = i16;
        if (i16 >= Integer.MAX_VALUE) {
            v0Var.X3 = 0;
        }
        com.tencent.mm.sdk.platformtools.m2.j(v0Var.f444143f, "fastCommentList.size:" + list.size() + ", version:" + v0Var.X3, null);
        return oh5.f0.f319900a;
    }
}
