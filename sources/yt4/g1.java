package yt4;

import java.util.Collections;
import java.util.Objects;

/* loaded from: classes5.dex */
public enum g1 implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f439621d = null;

    g1() {
    }

    @Override // zq.q
    public Object get() {
        Object e1Var = this.f439621d;
        if (e1Var == null) {
            synchronized (this) {
                e1Var = this.f439621d;
                if (e1Var == null) {
                    e1Var = new e1();
                    this.f439621d = e1Var;
                }
            }
        }
        return (e1) e1Var;
    }

    @Override // zq.q
    public Object getQualifierAttribute(String str) {
        str.getClass();
        switch (str) {
            case "dependencies":
                return Collections.EMPTY_LIST;
            case "onProcess":
                return f1.f439596a;
            case "creator":
                return Void.class;
            default:
                return null;
        }
    }

    @Override // zq.q
    public boolean hasKey(Object obj) {
        return Objects.equals(obj, cv4.a.ON_SPLASH);
    }

    @Override // zq.q
    public boolean hasNoKeys() {
        return false;
    }

    @Override // java.lang.Enum
    public String toString() {
        return "provider ".concat(e1.class.getName());
    }
}
