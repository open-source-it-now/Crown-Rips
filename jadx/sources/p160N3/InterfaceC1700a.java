package p160N3;

import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* JADX WARN: Method from annotation default annotation not found: hasConstants */
/* JADX INFO: renamed from: N3.a */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
@Retention(RetentionPolicy.RUNTIME)
public @interface InterfaceC1700a {
    boolean canOverrideExistingModule() default false;

    boolean isCxxModule() default false;

    String name();

    boolean needsEagerInit() default false;
}
