package yv0;

import java.util.Collections;
import java.util.Objects;

/* loaded from: classes.dex */
public enum b0 implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f439841d = null;

    b0() {
    }

    @Override // zq.q
    public Object get() {
        Object a0Var = this.f439841d;
        if (a0Var == null) {
            synchronized (this) {
                a0Var = this.f439841d;
                if (a0Var == null) {
                    a0Var = new a0();
                    this.f439841d = a0Var;
                }
            }
        }
        return (a0) a0Var;
    }

    @Override // zq.q
    public Object getQualifierAttribute(String str) {
        str.getClass();
        switch (str) {
            case "onProcess":
                return Collections.EMPTY_LIST;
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
        return Objects.equals(obj, 37) || Objects.equals(obj, 65);
    }

    @Override // zq.q
    public boolean hasNoKeys() {
        return false;
    }

    @Override // java.lang.Enum
    public String toString() {
        return "provider ".concat(a0.class.getName());
    }
}
