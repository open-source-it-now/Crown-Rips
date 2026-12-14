.class public final Lv0/f;
.super Ljava/lang/Object;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"

# interfaces
.implements Lu0/h$c;


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public a(Lu0/h$b;)Lu0/h;
    .locals 6

    .line 1
    const-string p0, "configuration"

    .line 2
    .line 3
    invoke-static {p1, p0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    new-instance v0, Lv0/d;

    .line 7
    .line 8
    iget-object v1, p1, Lu0/h$b;->a:Landroid/content/Context;

    .line 9
    .line 10
    iget-object v2, p1, Lu0/h$b;->b:Ljava/lang/String;

    .line 11
    .line 12
    iget-object v3, p1, Lu0/h$b;->c:Lu0/h$a;

    .line 13
    .line 14
    iget-boolean v4, p1, Lu0/h$b;->d:Z

    .line 15
    .line 16
    iget-boolean v5, p1, Lu0/h$b;->e:Z

    .line 17
    .line 18
    invoke-direct/range {v0 .. v5}, Lv0/d;-><init>(Landroid/content/Context;Ljava/lang/String;Lu0/h$a;ZZ)V

    .line 19
    .line 20
    .line 21
    return-object v0
.end method
