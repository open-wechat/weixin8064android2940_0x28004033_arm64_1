package z50;

import com.tencent.mm.autogen.events.BannerOnInitEvent;
import java.util.Objects;

/* loaded from: classes5.dex */
public enum d0 implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f441944d = null;

    d0() {
    }

    @Override // zq.q
    public Object get() {
        Object b0Var = this.f441944d;
        if (b0Var == null) {
            synchronized (this) {
                b0Var = this.f441944d;
                if (b0Var == null) {
                    b0Var = new b0();
                    this.f441944d = b0Var;
                }
            }
        }
        return (b0) b0Var;
    }

    @Override // zq.q
    public Object getQualifierAttribute(String str) {
        str.getClass();
        switch (str) {
            case "onProcess":
                return c0.f441939a;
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
        return Objects.equals(obj, BannerOnInitEvent.class);
    }

    @Override // zq.q
    public boolean hasNoKeys() {
        return false;
    }

    @Override // java.lang.Enum
    public String toString() {
        return "provider ".concat(b0.class.getName());
    }
}
