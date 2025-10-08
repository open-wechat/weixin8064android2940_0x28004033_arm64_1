package zb;

import java.lang.reflect.Field;
import kotlin.jvm.internal.q;

/* loaded from: classes6.dex */
public final class i extends q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Class f443251d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f443252e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(Class cls, String str) {
        super(0);
        this.f443251d = cls;
        this.f443252e = str;
    }

    @Override // di5.a
    public Object invoke() throws NoSuchFieldException, SecurityException {
        Field declaredField = this.f443251d.getDeclaredField(this.f443252e);
        declaredField.setAccessible(true);
        return declaredField;
    }
}
