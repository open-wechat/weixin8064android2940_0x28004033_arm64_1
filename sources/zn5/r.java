package zn5;

import java.util.Iterator;
import java.util.Map;
import java.util.Properties;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes14.dex */
public class r {

    /* renamed from: e */
    public static final r f446407e = new r();

    /* renamed from: f */
    public static final b f446408f = new p();

    /* renamed from: a */
    public final AtomicReference f446409a = new AtomicReference();

    /* renamed from: b */
    public final AtomicReference f446410b = new AtomicReference();

    /* renamed from: c */
    public final AtomicReference f446411c;

    /* renamed from: d */
    public final AtomicReference f446412d;

    public r() {
        new AtomicReference();
        this.f446411c = new AtomicReference();
        this.f446412d = new AtomicReference();
    }

    public static Object d(Class cls, Properties properties) {
        Properties properties2 = (Properties) properties.clone();
        String simpleName = cls.getSimpleName();
        String property = properties2.getProperty("rxjava.plugin." + simpleName + ".implementation");
        if (property == null) {
            Iterator it = properties2.entrySet().iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                Map.Entry entry = (Map.Entry) it.next();
                String string = entry.getKey().toString();
                if (string.startsWith("rxjava.plugin.") && string.endsWith(".class") && simpleName.equals(entry.getValue().toString())) {
                    String str = "rxjava.plugin." + string.substring(0, string.length() - 6).substring(14) + ".impl";
                    String property2 = properties2.getProperty(str);
                    if (property2 == null) {
                        throw new IllegalStateException("Implementing class declaration for " + simpleName + " missing: " + str);
                    }
                    property = property2;
                }
            }
        }
        if (property == null) {
            return null;
        }
        try {
            return Class.forName(property).asSubclass(cls).newInstance();
        } catch (ClassCastException e16) {
            throw new IllegalStateException(simpleName + " implementation is not an instance of " + simpleName + ": " + property, e16);
        } catch (ClassNotFoundException e17) {
            throw new IllegalStateException(simpleName + " implementation class not found: " + property, e17);
        } catch (IllegalAccessException e18) {
            throw new IllegalStateException(simpleName + " implementation not able to be accessed: " + property, e18);
        } catch (InstantiationException e19) {
            throw new IllegalStateException(simpleName + " implementation not able to be instantiated: " + property, e19);
        }
    }

    public a a() {
        AtomicReference atomicReference = this.f446411c;
        if (atomicReference.get() == null) {
            Object objD = d(a.class, System.getProperties());
            if (objD == null) {
                q qVar = new q(this);
                while (!atomicReference.compareAndSet(null, qVar) && atomicReference.get() == null) {
                }
            } else {
                a aVar = (a) objD;
                while (!atomicReference.compareAndSet(null, aVar) && atomicReference.get() == null) {
                }
            }
        }
        return (a) atomicReference.get();
    }

    public b b() {
        AtomicReference atomicReference = this.f446409a;
        if (atomicReference.get() == null) {
            Object objD = d(b.class, System.getProperties());
            if (objD == null) {
                b bVar = f446408f;
                while (!atomicReference.compareAndSet(null, bVar) && atomicReference.get() == null) {
                }
            } else {
                b bVar2 = (b) objD;
                while (!atomicReference.compareAndSet(null, bVar2) && atomicReference.get() == null) {
                }
            }
        }
        return (b) atomicReference.get();
    }

    public n c() {
        AtomicReference atomicReference = this.f446410b;
        if (atomicReference.get() == null) {
            Object objD = d(n.class, System.getProperties());
            if (objD == null) {
                o oVar = o.f446406a;
                while (!atomicReference.compareAndSet(null, oVar) && atomicReference.get() == null) {
                }
            } else {
                n nVar = (n) objD;
                while (!atomicReference.compareAndSet(null, nVar) && atomicReference.get() == null) {
                }
            }
        }
        return (n) atomicReference.get();
    }

    public s e() {
        AtomicReference atomicReference = this.f446412d;
        if (atomicReference.get() == null) {
            Object objD = d(s.class, System.getProperties());
            if (objD == null) {
                s sVar = s.f446413a;
                while (!atomicReference.compareAndSet(null, sVar) && atomicReference.get() == null) {
                }
            } else {
                s sVar2 = (s) objD;
                while (!atomicReference.compareAndSet(null, sVar2) && atomicReference.get() == null) {
                }
            }
        }
        return (s) atomicReference.get();
    }
}
