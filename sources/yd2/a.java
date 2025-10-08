package yd2;

import com.tencent.mm.protocal.protobuf.FinderContact;
import wq4.th1;

/* loaded from: classes.dex */
public final class a extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public static final a f434877d = new a();

    public a() {
        super(1);
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        th1 it = (th1) obj;
        kotlin.jvm.internal.o.g(it, "it");
        StringBuilder sb6 = new StringBuilder("username:");
        FinderContact finderContact = (FinderContact) it.getCustom(0);
        sb6.append(finderContact != null ? finderContact.getUsername() : null);
        sb6.append(",nickname:");
        FinderContact finderContact2 = (FinderContact) it.getCustom(0);
        sb6.append(finderContact2 != null ? finderContact2.getNickname() : null);
        sb6.append("; ");
        return sb6.toString();
    }
}
