.class public Lh8/p$a;
.super Ljava/lang/Object;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"

# interfaces
.implements Lh8/p;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lh8/p;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "a"
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lh8/p$a$a;
    }
.end annotation


# instance fields
.field private final a:Lh8/o;

.field private final b:Z

.field private final c:Lh8/k;


# direct methods
.method public constructor <init>(Lh8/o;ZLh8/k;)V
    .locals 1

    .line 1
    const-string v0, "pType"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object p1, p0, Lh8/p$a;->a:Lh8/o;

    .line 10
    .line 11
    iput-boolean p2, p0, Lh8/p$a;->b:Z

    .line 12
    .line 13
    iput-object p3, p0, Lh8/p$a;->c:Lh8/k;

    .line 14
    .line 15
    return-void
.end method


# virtual methods
.method public final a()Lh8/k;
    .locals 0

    .line 1
    iget-object p0, p0, Lh8/p$a;->c:Lh8/k;

    .line 2
    .line 3
    return-object p0
.end method

.method public final b()Lh8/o;
    .locals 0

    .line 1
    iget-object p0, p0, Lh8/p$a;->a:Lh8/o;

    .line 2
    .line 3
    return-object p0
.end method

.method public final c()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lh8/p$a;->b:Z

    .line 2
    .line 3
    return p0
.end method
