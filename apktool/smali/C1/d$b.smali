.class public final LC1/d$b;
.super Ljava/lang/Object;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LC1/d;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "b"
.end annotation


# instance fields
.field private a:I

.field private b:Ljava/lang/String;

.field private c:LI1/n;

.field private d:J

.field private e:J

.field private f:J

.field private g:LC1/j;

.field private h:LB1/a;

.field private i:LB1/c;

.field private j:LF1/b;

.field private k:Z

.field private final l:Landroid/content/Context;


# direct methods
.method private constructor <init>(Landroid/content/Context;)V
    .locals 2

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/4 v0, 0x1

    .line 3
    iput v0, p0, LC1/d$b;->a:I

    .line 4
    const-string v0, "image_cache"

    iput-object v0, p0, LC1/d$b;->b:Ljava/lang/String;

    const-wide/32 v0, 0x2800000

    .line 5
    iput-wide v0, p0, LC1/d$b;->d:J

    const-wide/32 v0, 0xa00000

    .line 6
    iput-wide v0, p0, LC1/d$b;->e:J

    const-wide/32 v0, 0x200000

    .line 7
    iput-wide v0, p0, LC1/d$b;->f:J

    .line 8
    new-instance v0, LC1/c;

    invoke-direct {v0}, LC1/c;-><init>()V

    iput-object v0, p0, LC1/d$b;->g:LC1/j;

    .line 9
    iput-object p1, p0, LC1/d$b;->l:Landroid/content/Context;

    return-void
.end method

.method synthetic constructor <init>(Landroid/content/Context;LC1/e;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, LC1/d$b;-><init>(Landroid/content/Context;)V

    return-void
.end method

.method static bridge synthetic a(LC1/d$b;)Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, LC1/d$b;->b:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method static bridge synthetic b(LC1/d$b;)LI1/n;
    .locals 0

    .line 1
    iget-object p0, p0, LC1/d$b;->c:LI1/n;

    .line 2
    .line 3
    return-object p0
.end method

.method static bridge synthetic c(LC1/d$b;)LB1/a;
    .locals 0

    .line 1
    iget-object p0, p0, LC1/d$b;->h:LB1/a;

    .line 2
    .line 3
    return-object p0
.end method

.method static bridge synthetic d(LC1/d$b;)LB1/c;
    .locals 0

    .line 1
    iget-object p0, p0, LC1/d$b;->i:LB1/c;

    .line 2
    .line 3
    return-object p0
.end method

.method static bridge synthetic e(LC1/d$b;)Landroid/content/Context;
    .locals 0

    .line 1
    iget-object p0, p0, LC1/d$b;->l:Landroid/content/Context;

    .line 2
    .line 3
    return-object p0
.end method

.method static bridge synthetic f(LC1/d$b;)LF1/b;
    .locals 0

    .line 1
    iget-object p0, p0, LC1/d$b;->j:LF1/b;

    .line 2
    .line 3
    return-object p0
.end method

.method static bridge synthetic g(LC1/d$b;)LC1/j;
    .locals 0

    .line 1
    iget-object p0, p0, LC1/d$b;->g:LC1/j;

    .line 2
    .line 3
    return-object p0
.end method

.method static bridge synthetic h(LC1/d$b;)Z
    .locals 0

    .line 1
    iget-boolean p0, p0, LC1/d$b;->k:Z

    .line 2
    .line 3
    return p0
.end method

.method static bridge synthetic i(LC1/d$b;)J
    .locals 2

    .line 1
    iget-wide v0, p0, LC1/d$b;->d:J

    .line 2
    .line 3
    return-wide v0
.end method

.method static bridge synthetic j(LC1/d$b;)J
    .locals 2

    .line 1
    iget-wide v0, p0, LC1/d$b;->e:J

    .line 2
    .line 3
    return-wide v0
.end method

.method static bridge synthetic k(LC1/d$b;)J
    .locals 2

    .line 1
    iget-wide v0, p0, LC1/d$b;->f:J

    .line 2
    .line 3
    return-wide v0
.end method

.method static bridge synthetic l(LC1/d$b;)I
    .locals 0

    .line 1
    iget p0, p0, LC1/d$b;->a:I

    .line 2
    .line 3
    return p0
.end method

.method static bridge synthetic m(LC1/d$b;LI1/n;)V
    .locals 0

    .line 1
    iput-object p1, p0, LC1/d$b;->c:LI1/n;

    .line 2
    .line 3
    return-void
.end method


# virtual methods
.method public n()LC1/d;
    .locals 1

    .line 1
    new-instance v0, LC1/d;

    .line 2
    .line 3
    invoke-direct {v0, p0}, LC1/d;-><init>(LC1/d$b;)V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method
