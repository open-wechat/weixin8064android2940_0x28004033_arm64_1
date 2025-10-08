package zr;

import com.tencent.mm.plugin.scanner.EventScanCodeTryPreloadWxaAttrsBeforeA8Key;
import java.util.Objects;

/* loaded from: classes5.dex */
public enum t4 implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f447155d = null;

    t4() {
    }

    @Override // zq.q
    public Object get() {
        Object r4Var = this.f447155d;
        if (r4Var == null) {
            synchronized (this) {
                r4Var = this.f447155d;
                if (r4Var == null) {
                    r4Var = new r4();
                    this.f447155d = r4Var;
                }
            }
        }
        return (r4) r4Var;
    }

    @Override // zq.q
    public Object getQualifierAttribute(String str) {
        str.getClass();
        switch (str) {
            case "onProcess":
                return s4.f447143a;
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
        return Objects.equals(obj, EventScanCodeTryPreloadWxaAttrsBeforeA8Key.class);
    }

    @Override // zq.q
    public boolean hasNoKeys() {
        return false;
    }

    @Override // java.lang.Enum
    public String toString() {
        return "provider ".concat(r4.class.getName());
    }
}
