.class public final Lu1/g$a;
.super Ljava/lang/Object;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"

# interfaces
.implements Landroid/app/Application$ActivityLifecycleCallbacks;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lu1/g;->z(Landroid/app/Application;Ljava/lang/String;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation


# direct methods
.method constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public onActivityCreated(Landroid/app/Activity;Landroid/os/Bundle;)V
    .locals 2

    .line 1
    const-string p0, "activity"

    .line 2
    .line 3
    invoke-static {p1, p0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    sget-object p0, Le3/J;->e:Le3/J$a;

    .line 7
    .line 8
    sget-object p2, Lcom/facebook/Z;->e:Lcom/facebook/Z;

    .line 9
    .line 10
    invoke-static {}, Lu1/g;->h()Ljava/lang/String;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    const-string v1, "onActivityCreated"

    .line 15
    .line 16
    invoke-virtual {p0, p2, v0, v1}, Le3/J$a;->b(Lcom/facebook/Z;Ljava/lang/String;Ljava/lang/String;)V

    .line 17
    .line 18
    .line 19
    invoke-static {}, Lu1/h;->a()V

    .line 20
    .line 21
    .line 22
    invoke-static {p1}, Lu1/g;->q(Landroid/app/Activity;)V

    .line 23
    .line 24
    .line 25
    return-void
.end method

.method public onActivityDestroyed(Landroid/app/Activity;)V
    .locals 3

    .line 1
    const-string p0, "activity"

    .line 2
    .line 3
    invoke-static {p1, p0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    sget-object p0, Le3/J;->e:Le3/J$a;

    .line 7
    .line 8
    sget-object v0, Lcom/facebook/Z;->e:Lcom/facebook/Z;

    .line 9
    .line 10
    invoke-static {}, Lu1/g;->h()Ljava/lang/String;

    .line 11
    .line 12
    .line 13
    move-result-object v1

    .line 14
    const-string v2, "onActivityDestroyed"

    .line 15
    .line 16
    invoke-virtual {p0, v0, v1, v2}, Le3/J$a;->b(Lcom/facebook/Z;Ljava/lang/String;Ljava/lang/String;)V

    .line 17
    .line 18
    .line 19
    sget-object p0, Lu1/g;->a:Lu1/g;

    .line 20
    .line 21
    invoke-static {p0, p1}, Lu1/g;->i(Lu1/g;Landroid/app/Activity;)V

    .line 22
    .line 23
    .line 24
    return-void
.end method

.method public onActivityPaused(Landroid/app/Activity;)V
    .locals 3

    .line 1
    const-string p0, "activity"

    .line 2
    .line 3
    invoke-static {p1, p0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    sget-object p0, Le3/J;->e:Le3/J$a;

    .line 7
    .line 8
    sget-object v0, Lcom/facebook/Z;->e:Lcom/facebook/Z;

    .line 9
    .line 10
    invoke-static {}, Lu1/g;->h()Ljava/lang/String;

    .line 11
    .line 12
    .line 13
    move-result-object v1

    .line 14
    const-string v2, "onActivityPaused"

    .line 15
    .line 16
    invoke-virtual {p0, v0, v1, v2}, Le3/J$a;->b(Lcom/facebook/Z;Ljava/lang/String;Ljava/lang/String;)V

    .line 17
    .line 18
    .line 19
    invoke-static {}, Lu1/h;->a()V

    .line 20
    .line 21
    .line 22
    sget-object p0, Lu1/g;->a:Lu1/g;

    .line 23
    .line 24
    invoke-static {p0, p1}, Lu1/g;->j(Lu1/g;Landroid/app/Activity;)V

    .line 25
    .line 26
    .line 27
    return-void
.end method

.method public onActivityResumed(Landroid/app/Activity;)V
    .locals 3

    .line 1
    const-string p0, "activity"

    .line 2
    .line 3
    invoke-static {p1, p0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    sget-object p0, Le3/J;->e:Le3/J$a;

    .line 7
    .line 8
    sget-object v0, Lcom/facebook/Z;->e:Lcom/facebook/Z;

    .line 9
    .line 10
    invoke-static {}, Lu1/g;->h()Ljava/lang/String;

    .line 11
    .line 12
    .line 13
    move-result-object v1

    .line 14
    const-string v2, "onActivityResumed"

    .line 15
    .line 16
    invoke-virtual {p0, v0, v1, v2}, Le3/J$a;->b(Lcom/facebook/Z;Ljava/lang/String;Ljava/lang/String;)V

    .line 17
    .line 18
    .line 19
    invoke-static {}, Lu1/h;->a()V

    .line 20
    .line 21
    .line 22
    invoke-static {p1}, Lu1/g;->w(Landroid/app/Activity;)V

    .line 23
    .line 24
    .line 25
    return-void
.end method

.method public onActivitySaveInstanceState(Landroid/app/Activity;Landroid/os/Bundle;)V
    .locals 1

    .line 1
    const-string p0, "activity"

    .line 2
    .line 3
    invoke-static {p1, p0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string p0, "outState"

    .line 7
    .line 8
    invoke-static {p2, p0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    sget-object p0, Le3/J;->e:Le3/J$a;

    .line 12
    .line 13
    sget-object p1, Lcom/facebook/Z;->e:Lcom/facebook/Z;

    .line 14
    .line 15
    invoke-static {}, Lu1/g;->h()Ljava/lang/String;

    .line 16
    .line 17
    .line 18
    move-result-object p2

    .line 19
    const-string v0, "onActivitySaveInstanceState"

    .line 20
    .line 21
    invoke-virtual {p0, p1, p2, v0}, Le3/J$a;->b(Lcom/facebook/Z;Ljava/lang/String;Ljava/lang/String;)V

    .line 22
    .line 23
    .line 24
    return-void
.end method

.method public onActivityStarted(Landroid/app/Activity;)V
    .locals 2

    .line 1
    const-string p0, "activity"

    .line 2
    .line 3
    invoke-static {p1, p0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-static {}, Lu1/g;->g()I

    .line 7
    .line 8
    .line 9
    move-result p0

    .line 10
    add-int/lit8 p0, p0, 0x1

    .line 11
    .line 12
    invoke-static {p0}, Lu1/g;->k(I)V

    .line 13
    .line 14
    .line 15
    sget-object p0, Le3/J;->e:Le3/J$a;

    .line 16
    .line 17
    sget-object p1, Lcom/facebook/Z;->e:Lcom/facebook/Z;

    .line 18
    .line 19
    invoke-static {}, Lu1/g;->h()Ljava/lang/String;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    const-string v1, "onActivityStarted"

    .line 24
    .line 25
    invoke-virtual {p0, p1, v0, v1}, Le3/J$a;->b(Lcom/facebook/Z;Ljava/lang/String;Ljava/lang/String;)V

    .line 26
    .line 27
    .line 28
    return-void
.end method

.method public onActivityStopped(Landroid/app/Activity;)V
    .locals 2

    .line 1
    const-string p0, "activity"

    .line 2
    .line 3
    invoke-static {p1, p0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    sget-object p0, Le3/J;->e:Le3/J$a;

    .line 7
    .line 8
    sget-object p1, Lcom/facebook/Z;->e:Lcom/facebook/Z;

    .line 9
    .line 10
    invoke-static {}, Lu1/g;->h()Ljava/lang/String;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    const-string v1, "onActivityStopped"

    .line 15
    .line 16
    invoke-virtual {p0, p1, v0, v1}, Le3/J$a;->b(Lcom/facebook/Z;Ljava/lang/String;Ljava/lang/String;)V

    .line 17
    .line 18
    .line 19
    sget-object p0, Li1/p;->b:Li1/p$a;

    .line 20
    .line 21
    invoke-virtual {p0}, Li1/p$a;->h()V

    .line 22
    .line 23
    .line 24
    invoke-static {}, Lu1/g;->g()I

    .line 25
    .line 26
    .line 27
    move-result p0

    .line 28
    add-int/lit8 p0, p0, -0x1

    .line 29
    .line 30
    invoke-static {p0}, Lu1/g;->k(I)V

    .line 31
    .line 32
    .line 33
    return-void
.end method
