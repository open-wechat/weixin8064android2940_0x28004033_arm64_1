package zr;

import com.tencent.mm.autogen.events.UpdateAppBrandNotifyMessageEvent;
import java.util.Objects;

/* loaded from: classes5.dex */
public enum b6 implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f447022d = null;

    b6() {
    }

    @Override // zq.q
    public Object get() {
        Object z5Var = this.f447022d;
        if (z5Var == null) {
            synchronized (this) {
                z5Var = this.f447022d;
                if (z5Var == null) {
                    z5Var = new z5();
                    this.f447022d = z5Var;
                }
            }
        }
        return (z5) z5Var;
    }

    @Override // zq.q
    public Object getQualifierAttribute(String str) {
        str.getClass();
        switch (str) {
            case "onProcess":
                return a6.f447008a;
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
        return Objects.equals(obj, UpdateAppBrandNotifyMessageEvent.class);
    }

    @Override // zq.q
    public boolean hasNoKeys() {
        return false;
    }

    @Override // java.lang.Enum
    public String toString() {
        return "provider ".concat(z5.class.getName());
    }
}
