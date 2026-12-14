package kotlin.reflect;

import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: kotlin.reflect.c */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public interface InterfaceC8063c extends InterfaceC8062b {
    Object call(Object... objArr);

    Object callBy(Map map);

    String getName();

    List getParameters();

    InterfaceC8075o getReturnType();

    List getTypeParameters();

    EnumC8078r getVisibility();

    boolean isAbstract();

    boolean isFinal();

    boolean isOpen();

    boolean isSuspend();
}
