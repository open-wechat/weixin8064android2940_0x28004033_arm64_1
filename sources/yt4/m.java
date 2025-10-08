package yt4;

import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes8.dex */
public final class m implements ie0.c {

    /* renamed from: a, reason: collision with root package name */
    public static final m f439653a = new m();

    @Override // ie0.c
    public final Object a(String str, String str2, String str3, String str4, String str5, Object obj, Object[] objArr) {
        p pVar = p.f439667a;
        m2.j("ExportFileHooker", "ExportFileHooker", null);
        if (fu4.t.f233727a.d(h0.STORAGE, g0.L, new l(str, str4, obj, objArr))) {
            m2.j("ExportFileHooker", "ExportFileHooker, 2", null);
            return null;
        }
        m2.j("ExportFileHooker", "ExportFileHooker, 1", null);
        p pVar2 = p.f439667a;
        kotlin.jvm.internal.o.d(str);
        kotlin.jvm.internal.o.d(str4);
        kotlin.jvm.internal.o.d(objArr);
        return pVar2.a(str, str4, obj, objArr, Boolean.FALSE);
    }
}
