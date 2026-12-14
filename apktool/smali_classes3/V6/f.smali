.class public abstract LV6/f;
.super Ljava/lang/Object;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"


# static fields
.field private static final a:LF6/d;


# direct methods
.method static constructor <clinit>()V
    .locals 3

    .line 1
    new-instance v0, LF6/d;

    .line 2
    .line 3
    sget-object v1, LF6/b;->a:LF6/b;

    .line 4
    .line 5
    const-string v2, "ExpoModulesCore"

    .line 6
    .line 7
    invoke-virtual {v1, v2}, LF6/b;->a(Ljava/lang/String;)LF6/a;

    .line 8
    .line 9
    .line 10
    move-result-object v1

    .line 11
    invoke-static {v1}, Lkotlin/collections/CollectionsKt;->e(Ljava/lang/Object;)Ljava/util/List;

    .line 12
    .line 13
    .line 14
    move-result-object v1

    .line 15
    invoke-direct {v0, v1}, LF6/d;-><init>(Ljava/util/List;)V

    .line 16
    .line 17
    .line 18
    sput-object v0, LV6/f;->a:LF6/d;

    .line 19
    .line 20
    return-void
.end method

.method public static final a()LF6/d;
    .locals 1

    .line 1
    sget-object v0, LV6/f;->a:LF6/d;

    .line 2
    .line 3
    return-object v0
.end method
