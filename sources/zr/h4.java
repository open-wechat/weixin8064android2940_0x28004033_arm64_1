package zr;

import com.tencent.mm.autogen.events.AppBrandSetServiceUnreadCountEvent;
import java.util.Objects;

/* loaded from: classes5.dex */
public enum h4 implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f447069d = null;

    h4() {
    }

    @Override // zq.q
    public Object get() {
        Object f4Var = this.f447069d;
        if (f4Var == null) {
            synchronized (this) {
                f4Var = this.f447069d;
                if (f4Var == null) {
                    f4Var = new f4();
                    this.f447069d = f4Var;
                }
            }
        }
        return (f4) f4Var;
    }

    @Override // zq.q
    public Object getQualifierAttribute(String str) {
        str.getClass();
        switch (str) {
            case "onProcess":
                return g4.f447058a;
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
        return Objects.equals(obj, AppBrandSetServiceUnreadCountEvent.class);
    }

    @Override // zq.q
    public boolean hasNoKeys() {
        return false;
    }

    @Override // java.lang.Enum
    public String toString() {
        return "provider ".concat(f4.class.getName());
    }
}
