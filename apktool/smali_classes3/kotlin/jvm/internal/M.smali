.class public final synthetic Lkotlin/jvm/internal/M;
.super Ljava/lang/Object;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# instance fields
.field public final synthetic a:Lkotlin/jvm/internal/N;


# direct methods
.method public synthetic constructor <init>(Lkotlin/jvm/internal/N;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lkotlin/jvm/internal/M;->a:Lkotlin/jvm/internal/N;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    iget-object p0, p0, Lkotlin/jvm/internal/M;->a:Lkotlin/jvm/internal/N;

    .line 2
    .line 3
    check-cast p1, Lkotlin/reflect/KTypeProjection;

    .line 4
    .line 5
    invoke-static {p0, p1}, Lkotlin/jvm/internal/N;->b(Lkotlin/jvm/internal/N;Lkotlin/reflect/KTypeProjection;)Ljava/lang/CharSequence;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    return-object p0
.end method
