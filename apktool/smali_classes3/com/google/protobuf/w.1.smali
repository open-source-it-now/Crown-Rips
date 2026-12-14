.class public Lcom/google/protobuf/w;
.super Ljava/lang/Object;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/google/protobuf/w$a;
    }
.end annotation


# instance fields
.field private final a:Lcom/google/protobuf/w$a;

.field private final b:Ljava/lang/Object;

.field private final c:Ljava/lang/Object;


# direct methods
.method private constructor <init>(Lcom/google/protobuf/e0$b;Ljava/lang/Object;Lcom/google/protobuf/e0$b;Ljava/lang/Object;)V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Lcom/google/protobuf/w$a;

    .line 5
    .line 6
    invoke-direct {v0, p1, p2, p3, p4}, Lcom/google/protobuf/w$a;-><init>(Lcom/google/protobuf/e0$b;Ljava/lang/Object;Lcom/google/protobuf/e0$b;Ljava/lang/Object;)V

    .line 7
    .line 8
    .line 9
    iput-object v0, p0, Lcom/google/protobuf/w;->a:Lcom/google/protobuf/w$a;

    .line 10
    .line 11
    iput-object p2, p0, Lcom/google/protobuf/w;->b:Ljava/lang/Object;

    .line 12
    .line 13
    iput-object p4, p0, Lcom/google/protobuf/w;->c:Ljava/lang/Object;

    .line 14
    .line 15
    return-void
.end method

.method public static b(Lcom/google/protobuf/e0$b;Ljava/lang/Object;Lcom/google/protobuf/e0$b;Ljava/lang/Object;)Lcom/google/protobuf/w;
    .locals 1

    .line 1
    new-instance v0, Lcom/google/protobuf/w;

    .line 2
    .line 3
    invoke-direct {v0, p0, p1, p2, p3}, Lcom/google/protobuf/w;-><init>(Lcom/google/protobuf/e0$b;Ljava/lang/Object;Lcom/google/protobuf/e0$b;Ljava/lang/Object;)V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method


# virtual methods
.method a()Lcom/google/protobuf/w$a;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/google/protobuf/w;->a:Lcom/google/protobuf/w$a;

    .line 2
    .line 3
    return-object p0
.end method
