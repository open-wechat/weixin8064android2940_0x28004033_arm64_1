package yt4;

import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes8.dex */
public final class o implements ie0.c {

    /* renamed from: a, reason: collision with root package name */
    public static final o f439662a = new o();

    @Override // ie0.c
    public final Object a(String str, String str2, String str3, String str4, String str5, Object obj, Object[] objArr) {
        p pVar = p.f439667a;
        m2.j("ExportFileHooker", "saveBitmapToImage", null);
        if (fu4.t.f233727a.d(h0.STORAGE, g0.L, new n(str, str4, obj, objArr))) {
            return null;
        }
        p pVar2 = p.f439667a;
        kotlin.jvm.internal.o.d(str);
        kotlin.jvm.internal.o.d(str4);
        kotlin.jvm.internal.o.d(objArr);
        return pVar2.b(str, str4, obj, objArr, Boolean.FALSE);
    }
}
