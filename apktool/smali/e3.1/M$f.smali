.class public final Le3/M$f;
.super Ljava/lang/Object;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Le3/M;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "f"
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Le3/M$f$a;
    }
.end annotation


# static fields
.field public static final c:Le3/M$f$a;


# instance fields
.field private a:Le3/M$e;

.field private b:I


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Le3/M$f$a;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, Le3/M$f$a;-><init>(Lkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 5
    .line 6
    .line 7
    sput-object v0, Le3/M$f;->c:Le3/M$f$a;

    .line 8
    .line 9
    return-void
.end method

.method private constructor <init>()V
    .locals 0

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public synthetic constructor <init>(Lkotlin/jvm/internal/DefaultConstructorMarker;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Le3/M$f;-><init>()V

    return-void
.end method

.method public static final synthetic a(Le3/M$f;Le3/M$e;)V
    .locals 0

    .line 1
    iput-object p1, p0, Le3/M$f;->a:Le3/M$e;

    .line 2
    .line 3
    return-void
.end method

.method public static final synthetic b(Le3/M$f;I)V
    .locals 0

    .line 1
    iput p1, p0, Le3/M$f;->b:I

    .line 2
    .line 3
    return-void
.end method


# virtual methods
.method public final c()Le3/M$e;
    .locals 0

    .line 1
    iget-object p0, p0, Le3/M$f;->a:Le3/M$e;

    .line 2
    .line 3
    return-object p0
.end method

.method public final d()I
    .locals 0

    .line 1
    iget p0, p0, Le3/M$f;->b:I

    .line 2
    .line 3
    return p0
.end method
