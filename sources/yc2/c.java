package yc2;

import com.tencent.mm.protocal.protobuf.FinderCommentInfo;

/* loaded from: classes.dex */
public final class c extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public static final c f433763d = new c();

    public c() {
        super(1);
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        FinderCommentInfo it = (FinderCommentInfo) obj;
        kotlin.jvm.internal.o.g(it, "it");
        return String.valueOf(it.getUsername());
    }
}
