package zr;

import com.tencent.mm.autogen.events.UpdateWxaOptionsEvent;
import java.util.Objects;

/* loaded from: classes5.dex */
public enum e6 implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f447045d = null;

    e6() {
    }

    @Override // zq.q
    public Object get() {
        Object c6Var = this.f447045d;
        if (c6Var == null) {
            synchronized (this) {
                c6Var = this.f447045d;
                if (c6Var == null) {
                    c6Var = new c6();
                    this.f447045d = c6Var;
                }
            }
        }
        return (c6) c6Var;
    }

    @Override // zq.q
    public Object getQualifierAttribute(String str) {
        str.getClass();
        switch (str) {
            case "onProcess":
                return d6.f447037a;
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
        return Objects.equals(obj, UpdateWxaOptionsEvent.class);
    }

    @Override // zq.q
    public boolean hasNoKeys() {
        return false;
    }

    @Override // java.lang.Enum
    public String toString() {
        return "provider ".concat(c6.class.getName());
    }
}
