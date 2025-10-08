package zr;

import com.tencent.mm.autogen.events.LogoutEvent;
import java.util.Objects;

/* loaded from: classes5.dex */
public enum f5 implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f447057d = null;

    f5() {
    }

    @Override // zq.q
    public Object get() {
        Object d5Var = this.f447057d;
        if (d5Var == null) {
            synchronized (this) {
                d5Var = this.f447057d;
                if (d5Var == null) {
                    d5Var = new d5();
                    this.f447057d = d5Var;
                }
            }
        }
        return (d5) d5Var;
    }

    @Override // zq.q
    public Object getQualifierAttribute(String str) {
        str.getClass();
        switch (str) {
            case "onProcess":
                return e5.f447042a;
            case "creator":
                return Void.class;
            case "accountAware":
                return Boolean.FALSE;
            default:
                return null;
        }
    }

    @Override // zq.q
    public boolean hasKey(Object obj) {
        return Objects.equals(obj, LogoutEvent.class);
    }

    @Override // zq.q
    public boolean hasNoKeys() {
        return false;
    }

    @Override // java.lang.Enum
    public String toString() {
        return "provider ".concat(d5.class.getName());
    }
}
