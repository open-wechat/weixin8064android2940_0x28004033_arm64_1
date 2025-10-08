package zd2;

import android.content.res.Resources;
import java.util.Iterator;
import java.util.LinkedList;
import wq4.em;
import wq4.kg1;
import wq4.rh2;
import wq4.xa1;

/* loaded from: classes3.dex */
public final class b0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ yd2.c f443580d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ rh2 f443581e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ e0 f443582f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b0(yd2.c cVar, rh2 rh2Var, e0 e0Var) {
        super(0);
        this.f443580d = cVar;
        this.f443581e = rh2Var;
        this.f443582f = e0Var;
    }

    @Override // di5.a
    public Object invoke() throws Resources.NotFoundException {
        yd2.j0 j0VarD;
        LinkedList linkedList;
        Object next;
        yd2.c cVar = this.f443580d;
        cVar.f434884e.set(12, Long.valueOf(this.f443581e.getLong(2)));
        yd2.h0 h0Var = this.f443582f.f443740s;
        if (h0Var != null) {
            kg1 kg1Var = (kg1) cVar.f434884e.getCustom(8);
            String string = kg1Var != null ? kg1Var.getString(1) : null;
            boolean z16 = false;
            if (!(string == null || string.length() == 0) && (j0VarD = h0Var.d(string)) != null) {
                yd2.o oVar = (yd2.o) h0Var.f434909d.get(string);
                int iIndexOf = j0VarD.f434921b.indexOf(cVar);
                String string2 = cVar.f434884e.getString(2);
                if (string2 != null) {
                    if (string2.length() > 0) {
                        z16 = true;
                    }
                }
                if (z16 && (linkedList = j0VarD.f434923d.f415307g) != null) {
                    Iterator it = linkedList.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            next = null;
                            break;
                        }
                        next = it.next();
                        String string3 = cVar.f434884e.getString(2);
                        xa1 xa1Var = ((em) next).f398283d;
                        if (kotlin.jvm.internal.o.b(string3, xa1Var != null ? xa1Var.getString(2) : null)) {
                            break;
                        }
                    }
                    em emVar = (em) next;
                    if (emVar != null) {
                        xa1 xa1Var2 = emVar.f398283d;
                        if (xa1Var2 != null) {
                            xa1Var2.set(12, Long.valueOf(cVar.f434884e.getLong(12)));
                        }
                        String str = "updateLocalSeq " + cVar.f434884e.getLong(12) + ", " + cVar.f434884e.getString(2);
                        kotlin.jvm.internal.o.g(str, "str");
                        com.tencent.mm.sdk.platformtools.m2.j("Finder.BoxDataStore", "memDataLog ".concat(str), null);
                    }
                }
                if (iIndexOf >= 0) {
                    h0Var.b("notifier update index:" + iIndexOf + ", msg:" + cVar.g());
                    if (oVar != null) {
                        ((o62.y) oVar).f(new yd2.t(string, iIndexOf, 1, 102));
                    }
                }
            }
        }
        return oh5.f0.f319900a;
    }
}
