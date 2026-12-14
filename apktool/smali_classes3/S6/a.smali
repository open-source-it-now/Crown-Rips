.class public interface abstract LS6/a;
.super Ljava/lang/Object;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"


# direct methods
.method public static varargs a(LS6/a;LV6/s;[Ljava/lang/String;)V
    .locals 1

    .line 1
    new-instance v0, LS6/a$b;

    .line 2
    .line 3
    invoke-direct {v0, p1}, LS6/a$b;-><init>(LV6/s;)V

    .line 4
    .line 5
    .line 6
    invoke-static {p0, v0, p2}, LS6/a;->b(LS6/a;LA6/d;[Ljava/lang/String;)V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public static varargs b(LS6/a;LA6/d;[Ljava/lang/String;)V
    .locals 0

    .line 1
    if-nez p0, :cond_0

    .line 2
    .line 3
    const-string p0, "E_NO_PERMISSIONS"

    .line 4
    .line 5
    const-string p2, "Permissions module is null. Are you sure all the installed Expo modules are properly linked?"

    .line 6
    .line 7
    invoke-interface {p1, p0, p2}, LA6/d;->reject(Ljava/lang/String;Ljava/lang/String;)V

    .line 8
    .line 9
    .line 10
    return-void

    .line 11
    :cond_0
    invoke-interface {p0, p1, p2}, LS6/a;->e(LA6/d;[Ljava/lang/String;)V

    .line 12
    .line 13
    .line 14
    return-void
.end method

.method public static varargs f(LS6/a;LV6/s;[Ljava/lang/String;)V
    .locals 1

    .line 1
    new-instance v0, LS6/a$a;

    .line 2
    .line 3
    invoke-direct {v0, p1}, LS6/a$a;-><init>(LV6/s;)V

    .line 4
    .line 5
    .line 6
    invoke-static {p0, v0, p2}, LS6/a;->g(LS6/a;LA6/d;[Ljava/lang/String;)V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public static varargs g(LS6/a;LA6/d;[Ljava/lang/String;)V
    .locals 0

    .line 1
    if-nez p0, :cond_0

    .line 2
    .line 3
    const-string p0, "E_NO_PERMISSIONS"

    .line 4
    .line 5
    const-string p2, "Permissions module is null. Are you sure all the installed Expo modules are properly linked?"

    .line 6
    .line 7
    invoke-interface {p1, p0, p2}, LA6/d;->reject(Ljava/lang/String;Ljava/lang/String;)V

    .line 8
    .line 9
    .line 10
    return-void

    .line 11
    :cond_0
    invoke-interface {p0, p1, p2}, LS6/a;->d(LA6/d;[Ljava/lang/String;)V

    .line 12
    .line 13
    .line 14
    return-void
.end method


# virtual methods
.method public varargs abstract d(LA6/d;[Ljava/lang/String;)V
.end method

.method public varargs abstract e(LA6/d;[Ljava/lang/String;)V
.end method
