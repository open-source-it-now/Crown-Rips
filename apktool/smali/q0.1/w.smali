.class public final Lq0/w;
.super Ljava/lang/Object;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"

# interfaces
.implements Lu0/h$c;


# instance fields
.field private final a:Ljava/lang/String;

.field private final b:Ljava/io/File;

.field private final c:Ljava/util/concurrent/Callable;

.field private final d:Lu0/h$c;


# direct methods
.method public constructor <init>(Ljava/lang/String;Ljava/io/File;Ljava/util/concurrent/Callable;Lu0/h$c;)V
    .locals 1

    .line 1
    const-string v0, "mDelegate"

    .line 2
    .line 3
    invoke-static {p4, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object p1, p0, Lq0/w;->a:Ljava/lang/String;

    .line 10
    .line 11
    iput-object p2, p0, Lq0/w;->b:Ljava/io/File;

    .line 12
    .line 13
    iput-object p3, p0, Lq0/w;->c:Ljava/util/concurrent/Callable;

    .line 14
    .line 15
    iput-object p4, p0, Lq0/w;->d:Lu0/h$c;

    .line 16
    .line 17
    return-void
.end method


# virtual methods
.method public a(Lu0/h$b;)Lu0/h;
    .locals 8

    .line 1
    const-string v0, "configuration"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    new-instance v1, Lq0/v;

    .line 7
    .line 8
    iget-object v2, p1, Lu0/h$b;->a:Landroid/content/Context;

    .line 9
    .line 10
    iget-object v3, p0, Lq0/w;->a:Ljava/lang/String;

    .line 11
    .line 12
    iget-object v4, p0, Lq0/w;->b:Ljava/io/File;

    .line 13
    .line 14
    iget-object v5, p0, Lq0/w;->c:Ljava/util/concurrent/Callable;

    .line 15
    .line 16
    iget-object v0, p1, Lu0/h$b;->c:Lu0/h$a;

    .line 17
    .line 18
    iget v6, v0, Lu0/h$a;->a:I

    .line 19
    .line 20
    iget-object p0, p0, Lq0/w;->d:Lu0/h$c;

    .line 21
    .line 22
    invoke-interface {p0, p1}, Lu0/h$c;->a(Lu0/h$b;)Lu0/h;

    .line 23
    .line 24
    .line 25
    move-result-object v7

    .line 26
    invoke-direct/range {v1 .. v7}, Lq0/v;-><init>(Landroid/content/Context;Ljava/lang/String;Ljava/io/File;Ljava/util/concurrent/Callable;ILu0/h;)V

    .line 27
    .line 28
    .line 29
    return-object v1
.end method
