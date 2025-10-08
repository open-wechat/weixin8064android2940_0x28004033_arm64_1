package yt4;

import com.tencent.mm.sdk.platformtools.m2;
import java.lang.reflect.InvocationTargetException;
import java.util.HashMap;

/* loaded from: classes8.dex */
public final class r0 implements ie0.c {

    /* renamed from: a, reason: collision with root package name */
    public static final r0 f439679a = new r0();

    @Override // ie0.c
    public final Object a(String str, String str2, String str3, String str4, String str5, Object obj, Object[] objArr) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        HashMap map = s0.f439680a;
        m2.j("MicrophoneHooker", "HookMicroPhone", null);
        fu4.t tVar = fu4.t.f233727a;
        kotlin.jvm.internal.o.d(str4);
        if (fu4.t.b(tVar, str4, null, 2, null)) {
            return null;
        }
        obj.getClass().getMethod(str4, new Class[0]).invoke(obj, new Object[0]);
        return null;
    }
}
