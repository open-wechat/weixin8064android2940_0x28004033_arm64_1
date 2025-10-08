package zr;

import com.tencent.mm.autogen.events.AppActiveEvent;
import java.util.Objects;

/* loaded from: classes5.dex */
public enum v3 implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f447166d = null;

    v3() {
    }

    @Override // zq.q
    public Object get() {
        Object t3Var = this.f447166d;
        if (t3Var == null) {
            synchronized (this) {
                t3Var = this.f447166d;
                if (t3Var == null) {
                    t3Var = new t3();
                    this.f447166d = t3Var;
                }
            }
        }
        return (t3) t3Var;
    }

    @Override // zq.q
    public Object getQualifierAttribute(String str) {
        str.getClass();
        switch (str) {
            case "onProcess":
                return u3.f447156a;
            case "creator":
                return Void.class;
            case "accountAware":
                return Boolean.TRUE;
            default:
                return null;
        }
    }

    @Override // zq.q
    public boolean hasKey(Object obj) {
        return Objects.equals(obj, AppActiveEvent.class);
    }

    @Override // zq.q
    public boolean hasNoKeys() {
        return false;
    }

    @Override // java.lang.Enum
    public String toString() {
        return "provider ".concat(t3.class.getName());
    }
}
