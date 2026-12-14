.class public final LS9/k$a;
.super Ljava/lang/Object;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"

# interfaces
.implements LS9/c;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LS9/k;->a(LS9/b;Lo8/c;)Ljava/lang/Object;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation


# instance fields
.field final synthetic a:Lkotlin/jvm/internal/E;


# direct methods
.method public constructor <init>(Lkotlin/jvm/internal/E;)V
    .locals 0

    .line 1
    iput-object p1, p0, LS9/k$a;->a:Lkotlin/jvm/internal/E;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public b(Ljava/lang/Object;Lo8/c;)Ljava/lang/Object;
    .locals 0

    .line 1
    iget-object p2, p0, LS9/k$a;->a:Lkotlin/jvm/internal/E;

    .line 2
    .line 3
    iput-object p1, p2, Lkotlin/jvm/internal/E;->a:Ljava/lang/Object;

    .line 4
    .line 5
    new-instance p1, LT9/a;

    .line 6
    .line 7
    invoke-direct {p1, p0}, LT9/a;-><init>(Ljava/lang/Object;)V

    .line 8
    .line 9
    .line 10
    throw p1
.end method
