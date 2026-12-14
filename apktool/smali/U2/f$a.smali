.class LU2/f$a;
.super Ljava/lang/Object;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LU2/f;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x8
    name = "a"
.end annotation


# instance fields
.field a:LU2/f$a;

.field b:I

.field c:Ljava/util/LinkedList;

.field d:LU2/f$a;


# direct methods
.method private constructor <init>(LU2/f$a;ILjava/util/LinkedList;LU2/f$a;)V
    .locals 0

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 3
    iput-object p1, p0, LU2/f$a;->a:LU2/f$a;

    .line 4
    iput p2, p0, LU2/f$a;->b:I

    .line 5
    iput-object p3, p0, LU2/f$a;->c:Ljava/util/LinkedList;

    .line 6
    iput-object p4, p0, LU2/f$a;->d:LU2/f$a;

    return-void
.end method

.method synthetic constructor <init>(LU2/f$a;ILjava/util/LinkedList;LU2/f$a;LU2/g;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2, p3, p4}, LU2/f$a;-><init>(LU2/f$a;ILjava/util/LinkedList;LU2/f$a;)V

    return-void
.end method


# virtual methods
.method public toString()Ljava/lang/String;
    .locals 2

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 4
    .line 5
    .line 6
    const-string v1, "LinkedEntry(key: "

    .line 7
    .line 8
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 9
    .line 10
    .line 11
    iget p0, p0, LU2/f$a;->b:I

    .line 12
    .line 13
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 14
    .line 15
    .line 16
    const-string p0, ")"

    .line 17
    .line 18
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 19
    .line 20
    .line 21
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 22
    .line 23
    .line 24
    move-result-object p0

    .line 25
    return-object p0
.end method
