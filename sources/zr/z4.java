package zr;

import com.tencent.mm.autogen.events.FetchAppBrandInfoForMusicEvent;
import java.util.Objects;

/* loaded from: classes5.dex */
public enum z4 implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f447197d = null;

    z4() {
    }

    @Override // zq.q
    public Object get() {
        Object x4Var = this.f447197d;
        if (x4Var == null) {
            synchronized (this) {
                x4Var = this.f447197d;
                if (x4Var == null) {
                    x4Var = new x4();
                    this.f447197d = x4Var;
                }
            }
        }
        return (x4) x4Var;
    }

    @Override // zq.q
    public Object getQualifierAttribute(String str) {
        str.getClass();
        switch (str) {
            case "onProcess":
                return y4.f447185a;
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
        return Objects.equals(obj, FetchAppBrandInfoForMusicEvent.class);
    }

    @Override // zq.q
    public boolean hasNoKeys() {
        return false;
    }

    @Override // java.lang.Enum
    public String toString() {
        return "provider ".concat(x4.class.getName());
    }
}
