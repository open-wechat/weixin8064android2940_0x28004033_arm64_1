package zd2;

import java.util.LinkedList;
import wq4.gu1;

/* loaded from: classes2.dex */
public final class a1 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public static final a1 f443566d = new a1();

    public a1() {
        super(0);
    }

    @Override // di5.a
    public Object invoke() {
        LinkedList linkedList = new LinkedList();
        gu1 gu1Var = new gu1();
        gu1Var.set(0, 1);
        gu1Var.set(3, 1);
        linkedList.add(gu1Var);
        gu1 gu1Var2 = new gu1();
        gu1Var2.set(0, 3);
        linkedList.add(gu1Var2);
        return linkedList;
    }
}
