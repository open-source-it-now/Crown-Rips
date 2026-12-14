.class public Landroidx/biometric/f;
.super Landroidx/lifecycle/F;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/biometric/f$d;,
        Landroidx/biometric/f$b;,
        Landroidx/biometric/f$c;
    }
.end annotation


# instance fields
.field private A:Landroidx/lifecycle/s;

.field private d:Ljava/util/concurrent/Executor;

.field private e:Landroidx/biometric/BiometricPrompt$a;

.field private f:Landroidx/biometric/BiometricPrompt$d;

.field private g:Landroidx/biometric/BiometricPrompt$c;

.field private h:Landroidx/biometric/a;

.field private i:Landroidx/biometric/g;

.field private j:Landroid/content/DialogInterface$OnClickListener;

.field private k:Ljava/lang/CharSequence;

.field private l:I

.field private m:Z

.field private n:Z

.field private o:Z

.field private p:Z

.field private q:Z

.field private r:Landroidx/lifecycle/s;

.field private s:Landroidx/lifecycle/s;

.field private t:Landroidx/lifecycle/s;

.field private u:Landroidx/lifecycle/s;

.field private v:Landroidx/lifecycle/s;

.field private w:Z

.field private x:Landroidx/lifecycle/s;

.field private y:I

.field private z:Landroidx/lifecycle/s;


# direct methods
.method public constructor <init>()V
    .locals 2

    .line 1
    invoke-direct {p0}, Landroidx/lifecycle/F;-><init>()V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x0

    .line 5
    iput v0, p0, Landroidx/biometric/f;->l:I

    .line 6
    .line 7
    const/4 v1, 0x1

    .line 8
    iput-boolean v1, p0, Landroidx/biometric/f;->w:Z

    .line 9
    .line 10
    iput v0, p0, Landroidx/biometric/f;->y:I

    .line 11
    .line 12
    return-void
.end method

.method private static e0(Landroidx/lifecycle/s;Ljava/lang/Object;)V
    .locals 2

    .line 1
    invoke-static {}, Ljava/lang/Thread;->currentThread()Ljava/lang/Thread;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    invoke-virtual {v1}, Landroid/os/Looper;->getThread()Ljava/lang/Thread;

    .line 10
    .line 11
    .line 12
    move-result-object v1

    .line 13
    if-ne v0, v1, :cond_0

    .line 14
    .line 15
    invoke-virtual {p0, p1}, Landroidx/lifecycle/s;->n(Ljava/lang/Object;)V

    .line 16
    .line 17
    .line 18
    return-void

    .line 19
    :cond_0
    invoke-virtual {p0, p1}, Landroidx/lifecycle/s;->l(Ljava/lang/Object;)V

    .line 20
    .line 21
    .line 22
    return-void
.end method


# virtual methods
.method A()Z
    .locals 0

    .line 1
    iget-object p0, p0, Landroidx/biometric/f;->f:Landroidx/biometric/BiometricPrompt$d;

    .line 2
    .line 3
    if-eqz p0, :cond_1

    .line 4
    .line 5
    invoke-virtual {p0}, Landroidx/biometric/BiometricPrompt$d;->f()Z

    .line 6
    .line 7
    .line 8
    move-result p0

    .line 9
    if-eqz p0, :cond_0

    .line 10
    .line 11
    goto :goto_0

    .line 12
    :cond_0
    const/4 p0, 0x0

    .line 13
    return p0

    .line 14
    :cond_1
    :goto_0
    const/4 p0, 0x1

    .line 15
    return p0
.end method

.method B()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Landroidx/biometric/f;->o:Z

    .line 2
    .line 3
    return p0
.end method

.method C()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Landroidx/biometric/f;->p:Z

    .line 2
    .line 3
    return p0
.end method

.method D()Landroidx/lifecycle/LiveData;
    .locals 1

    .line 1
    iget-object v0, p0, Landroidx/biometric/f;->x:Landroidx/lifecycle/s;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    new-instance v0, Landroidx/lifecycle/s;

    .line 6
    .line 7
    invoke-direct {v0}, Landroidx/lifecycle/s;-><init>()V

    .line 8
    .line 9
    .line 10
    iput-object v0, p0, Landroidx/biometric/f;->x:Landroidx/lifecycle/s;

    .line 11
    .line 12
    :cond_0
    iget-object p0, p0, Landroidx/biometric/f;->x:Landroidx/lifecycle/s;

    .line 13
    .line 14
    return-object p0
.end method

.method E()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Landroidx/biometric/f;->w:Z

    .line 2
    .line 3
    return p0
.end method

.method F()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Landroidx/biometric/f;->q:Z

    .line 2
    .line 3
    return p0
.end method

.method G()Landroidx/lifecycle/LiveData;
    .locals 1

    .line 1
    iget-object v0, p0, Landroidx/biometric/f;->v:Landroidx/lifecycle/s;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    new-instance v0, Landroidx/lifecycle/s;

    .line 6
    .line 7
    invoke-direct {v0}, Landroidx/lifecycle/s;-><init>()V

    .line 8
    .line 9
    .line 10
    iput-object v0, p0, Landroidx/biometric/f;->v:Landroidx/lifecycle/s;

    .line 11
    .line 12
    :cond_0
    iget-object p0, p0, Landroidx/biometric/f;->v:Landroidx/lifecycle/s;

    .line 13
    .line 14
    return-object p0
.end method

.method H()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Landroidx/biometric/f;->m:Z

    .line 2
    .line 3
    return p0
.end method

.method I()V
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    iput-object v0, p0, Landroidx/biometric/f;->e:Landroidx/biometric/BiometricPrompt$a;

    .line 3
    .line 4
    return-void
.end method

.method J(Landroidx/biometric/c;)V
    .locals 1

    .line 1
    iget-object v0, p0, Landroidx/biometric/f;->s:Landroidx/lifecycle/s;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    new-instance v0, Landroidx/lifecycle/s;

    .line 6
    .line 7
    invoke-direct {v0}, Landroidx/lifecycle/s;-><init>()V

    .line 8
    .line 9
    .line 10
    iput-object v0, p0, Landroidx/biometric/f;->s:Landroidx/lifecycle/s;

    .line 11
    .line 12
    :cond_0
    iget-object p0, p0, Landroidx/biometric/f;->s:Landroidx/lifecycle/s;

    .line 13
    .line 14
    invoke-static {p0, p1}, Landroidx/biometric/f;->e0(Landroidx/lifecycle/s;Ljava/lang/Object;)V

    .line 15
    .line 16
    .line 17
    return-void
.end method

.method K(Z)V
    .locals 1

    .line 1
    iget-object v0, p0, Landroidx/biometric/f;->u:Landroidx/lifecycle/s;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    new-instance v0, Landroidx/lifecycle/s;

    .line 6
    .line 7
    invoke-direct {v0}, Landroidx/lifecycle/s;-><init>()V

    .line 8
    .line 9
    .line 10
    iput-object v0, p0, Landroidx/biometric/f;->u:Landroidx/lifecycle/s;

    .line 11
    .line 12
    :cond_0
    iget-object p0, p0, Landroidx/biometric/f;->u:Landroidx/lifecycle/s;

    .line 13
    .line 14
    invoke-static {p1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 15
    .line 16
    .line 17
    move-result-object p1

    .line 18
    invoke-static {p0, p1}, Landroidx/biometric/f;->e0(Landroidx/lifecycle/s;Ljava/lang/Object;)V

    .line 19
    .line 20
    .line 21
    return-void
.end method

.method L(Ljava/lang/CharSequence;)V
    .locals 1

    .line 1
    iget-object v0, p0, Landroidx/biometric/f;->t:Landroidx/lifecycle/s;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    new-instance v0, Landroidx/lifecycle/s;

    .line 6
    .line 7
    invoke-direct {v0}, Landroidx/lifecycle/s;-><init>()V

    .line 8
    .line 9
    .line 10
    iput-object v0, p0, Landroidx/biometric/f;->t:Landroidx/lifecycle/s;

    .line 11
    .line 12
    :cond_0
    iget-object p0, p0, Landroidx/biometric/f;->t:Landroidx/lifecycle/s;

    .line 13
    .line 14
    invoke-static {p0, p1}, Landroidx/biometric/f;->e0(Landroidx/lifecycle/s;Ljava/lang/Object;)V

    .line 15
    .line 16
    .line 17
    return-void
.end method

.method M(Landroidx/biometric/BiometricPrompt$b;)V
    .locals 1

    .line 1
    iget-object v0, p0, Landroidx/biometric/f;->r:Landroidx/lifecycle/s;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    new-instance v0, Landroidx/lifecycle/s;

    .line 6
    .line 7
    invoke-direct {v0}, Landroidx/lifecycle/s;-><init>()V

    .line 8
    .line 9
    .line 10
    iput-object v0, p0, Landroidx/biometric/f;->r:Landroidx/lifecycle/s;

    .line 11
    .line 12
    :cond_0
    iget-object p0, p0, Landroidx/biometric/f;->r:Landroidx/lifecycle/s;

    .line 13
    .line 14
    invoke-static {p0, p1}, Landroidx/biometric/f;->e0(Landroidx/lifecycle/s;Ljava/lang/Object;)V

    .line 15
    .line 16
    .line 17
    return-void
.end method

.method N(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Landroidx/biometric/f;->n:Z

    .line 2
    .line 3
    return-void
.end method

.method O(I)V
    .locals 0

    .line 1
    iput p1, p0, Landroidx/biometric/f;->l:I

    .line 2
    .line 3
    return-void
.end method

.method P(Landroidx/biometric/BiometricPrompt$a;)V
    .locals 0

    .line 1
    iput-object p1, p0, Landroidx/biometric/f;->e:Landroidx/biometric/BiometricPrompt$a;

    .line 2
    .line 3
    return-void
.end method

.method Q(Ljava/util/concurrent/Executor;)V
    .locals 0

    .line 1
    iput-object p1, p0, Landroidx/biometric/f;->d:Ljava/util/concurrent/Executor;

    .line 2
    .line 3
    return-void
.end method

.method R(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Landroidx/biometric/f;->o:Z

    .line 2
    .line 3
    return-void
.end method

.method S(Landroidx/biometric/BiometricPrompt$c;)V
    .locals 0

    .line 1
    iput-object p1, p0, Landroidx/biometric/f;->g:Landroidx/biometric/BiometricPrompt$c;

    .line 2
    .line 3
    return-void
.end method

.method T(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Landroidx/biometric/f;->p:Z

    .line 2
    .line 3
    return-void
.end method

.method U(Z)V
    .locals 1

    .line 1
    iget-object v0, p0, Landroidx/biometric/f;->x:Landroidx/lifecycle/s;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    new-instance v0, Landroidx/lifecycle/s;

    .line 6
    .line 7
    invoke-direct {v0}, Landroidx/lifecycle/s;-><init>()V

    .line 8
    .line 9
    .line 10
    iput-object v0, p0, Landroidx/biometric/f;->x:Landroidx/lifecycle/s;

    .line 11
    .line 12
    :cond_0
    iget-object p0, p0, Landroidx/biometric/f;->x:Landroidx/lifecycle/s;

    .line 13
    .line 14
    invoke-static {p1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 15
    .line 16
    .line 17
    move-result-object p1

    .line 18
    invoke-static {p0, p1}, Landroidx/biometric/f;->e0(Landroidx/lifecycle/s;Ljava/lang/Object;)V

    .line 19
    .line 20
    .line 21
    return-void
.end method

.method V(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Landroidx/biometric/f;->w:Z

    .line 2
    .line 3
    return-void
.end method

.method W(Ljava/lang/CharSequence;)V
    .locals 1

    .line 1
    iget-object v0, p0, Landroidx/biometric/f;->A:Landroidx/lifecycle/s;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    new-instance v0, Landroidx/lifecycle/s;

    .line 6
    .line 7
    invoke-direct {v0}, Landroidx/lifecycle/s;-><init>()V

    .line 8
    .line 9
    .line 10
    iput-object v0, p0, Landroidx/biometric/f;->A:Landroidx/lifecycle/s;

    .line 11
    .line 12
    :cond_0
    iget-object p0, p0, Landroidx/biometric/f;->A:Landroidx/lifecycle/s;

    .line 13
    .line 14
    invoke-static {p0, p1}, Landroidx/biometric/f;->e0(Landroidx/lifecycle/s;Ljava/lang/Object;)V

    .line 15
    .line 16
    .line 17
    return-void
.end method

.method X(I)V
    .locals 0

    .line 1
    iput p1, p0, Landroidx/biometric/f;->y:I

    .line 2
    .line 3
    return-void
.end method

.method Y(I)V
    .locals 1

    .line 1
    iget-object v0, p0, Landroidx/biometric/f;->z:Landroidx/lifecycle/s;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    new-instance v0, Landroidx/lifecycle/s;

    .line 6
    .line 7
    invoke-direct {v0}, Landroidx/lifecycle/s;-><init>()V

    .line 8
    .line 9
    .line 10
    iput-object v0, p0, Landroidx/biometric/f;->z:Landroidx/lifecycle/s;

    .line 11
    .line 12
    :cond_0
    iget-object p0, p0, Landroidx/biometric/f;->z:Landroidx/lifecycle/s;

    .line 13
    .line 14
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 15
    .line 16
    .line 17
    move-result-object p1

    .line 18
    invoke-static {p0, p1}, Landroidx/biometric/f;->e0(Landroidx/lifecycle/s;Ljava/lang/Object;)V

    .line 19
    .line 20
    .line 21
    return-void
.end method

.method Z(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Landroidx/biometric/f;->q:Z

    .line 2
    .line 3
    return-void
.end method

.method a0(Z)V
    .locals 1

    .line 1
    iget-object v0, p0, Landroidx/biometric/f;->v:Landroidx/lifecycle/s;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    new-instance v0, Landroidx/lifecycle/s;

    .line 6
    .line 7
    invoke-direct {v0}, Landroidx/lifecycle/s;-><init>()V

    .line 8
    .line 9
    .line 10
    iput-object v0, p0, Landroidx/biometric/f;->v:Landroidx/lifecycle/s;

    .line 11
    .line 12
    :cond_0
    iget-object p0, p0, Landroidx/biometric/f;->v:Landroidx/lifecycle/s;

    .line 13
    .line 14
    invoke-static {p1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 15
    .line 16
    .line 17
    move-result-object p1

    .line 18
    invoke-static {p0, p1}, Landroidx/biometric/f;->e0(Landroidx/lifecycle/s;Ljava/lang/Object;)V

    .line 19
    .line 20
    .line 21
    return-void
.end method

.method b0(Ljava/lang/CharSequence;)V
    .locals 0

    .line 1
    iput-object p1, p0, Landroidx/biometric/f;->k:Ljava/lang/CharSequence;

    .line 2
    .line 3
    return-void
.end method

.method c0(Landroidx/biometric/BiometricPrompt$d;)V
    .locals 0

    .line 1
    iput-object p1, p0, Landroidx/biometric/f;->f:Landroidx/biometric/BiometricPrompt$d;

    .line 2
    .line 3
    return-void
.end method

.method d0(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Landroidx/biometric/f;->m:Z

    .line 2
    .line 3
    return-void
.end method

.method f()I
    .locals 1

    .line 1
    iget-object v0, p0, Landroidx/biometric/f;->f:Landroidx/biometric/BiometricPrompt$d;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    iget-object p0, p0, Landroidx/biometric/f;->g:Landroidx/biometric/BiometricPrompt$c;

    .line 6
    .line 7
    invoke-static {v0, p0}, Landroidx/biometric/b;->b(Landroidx/biometric/BiometricPrompt$d;Landroidx/biometric/BiometricPrompt$c;)I

    .line 8
    .line 9
    .line 10
    move-result p0

    .line 11
    return p0

    .line 12
    :cond_0
    const/4 p0, 0x0

    .line 13
    return p0
.end method

.method g()Landroidx/biometric/a;
    .locals 2

    .line 1
    iget-object v0, p0, Landroidx/biometric/f;->h:Landroidx/biometric/a;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    new-instance v0, Landroidx/biometric/a;

    .line 6
    .line 7
    new-instance v1, Landroidx/biometric/f$b;

    .line 8
    .line 9
    invoke-direct {v1, p0}, Landroidx/biometric/f$b;-><init>(Landroidx/biometric/f;)V

    .line 10
    .line 11
    .line 12
    invoke-direct {v0, v1}, Landroidx/biometric/a;-><init>(Landroidx/biometric/a$d;)V

    .line 13
    .line 14
    .line 15
    iput-object v0, p0, Landroidx/biometric/f;->h:Landroidx/biometric/a;

    .line 16
    .line 17
    :cond_0
    iget-object p0, p0, Landroidx/biometric/f;->h:Landroidx/biometric/a;

    .line 18
    .line 19
    return-object p0
.end method

.method h()Landroidx/lifecycle/s;
    .locals 1

    .line 1
    iget-object v0, p0, Landroidx/biometric/f;->s:Landroidx/lifecycle/s;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    new-instance v0, Landroidx/lifecycle/s;

    .line 6
    .line 7
    invoke-direct {v0}, Landroidx/lifecycle/s;-><init>()V

    .line 8
    .line 9
    .line 10
    iput-object v0, p0, Landroidx/biometric/f;->s:Landroidx/lifecycle/s;

    .line 11
    .line 12
    :cond_0
    iget-object p0, p0, Landroidx/biometric/f;->s:Landroidx/lifecycle/s;

    .line 13
    .line 14
    return-object p0
.end method

.method i()Landroidx/lifecycle/LiveData;
    .locals 1

    .line 1
    iget-object v0, p0, Landroidx/biometric/f;->t:Landroidx/lifecycle/s;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    new-instance v0, Landroidx/lifecycle/s;

    .line 6
    .line 7
    invoke-direct {v0}, Landroidx/lifecycle/s;-><init>()V

    .line 8
    .line 9
    .line 10
    iput-object v0, p0, Landroidx/biometric/f;->t:Landroidx/lifecycle/s;

    .line 11
    .line 12
    :cond_0
    iget-object p0, p0, Landroidx/biometric/f;->t:Landroidx/lifecycle/s;

    .line 13
    .line 14
    return-object p0
.end method

.method j()Landroidx/lifecycle/LiveData;
    .locals 1

    .line 1
    iget-object v0, p0, Landroidx/biometric/f;->r:Landroidx/lifecycle/s;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    new-instance v0, Landroidx/lifecycle/s;

    .line 6
    .line 7
    invoke-direct {v0}, Landroidx/lifecycle/s;-><init>()V

    .line 8
    .line 9
    .line 10
    iput-object v0, p0, Landroidx/biometric/f;->r:Landroidx/lifecycle/s;

    .line 11
    .line 12
    :cond_0
    iget-object p0, p0, Landroidx/biometric/f;->r:Landroidx/lifecycle/s;

    .line 13
    .line 14
    return-object p0
.end method

.method k()I
    .locals 0

    .line 1
    iget p0, p0, Landroidx/biometric/f;->l:I

    .line 2
    .line 3
    return p0
.end method

.method l()Landroidx/biometric/g;
    .locals 1

    .line 1
    iget-object v0, p0, Landroidx/biometric/f;->i:Landroidx/biometric/g;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    new-instance v0, Landroidx/biometric/g;

    .line 6
    .line 7
    invoke-direct {v0}, Landroidx/biometric/g;-><init>()V

    .line 8
    .line 9
    .line 10
    iput-object v0, p0, Landroidx/biometric/f;->i:Landroidx/biometric/g;

    .line 11
    .line 12
    :cond_0
    iget-object p0, p0, Landroidx/biometric/f;->i:Landroidx/biometric/g;

    .line 13
    .line 14
    return-object p0
.end method

.method m()Landroidx/biometric/BiometricPrompt$a;
    .locals 1

    .line 1
    iget-object v0, p0, Landroidx/biometric/f;->e:Landroidx/biometric/BiometricPrompt$a;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    new-instance v0, Landroidx/biometric/f$a;

    .line 6
    .line 7
    invoke-direct {v0, p0}, Landroidx/biometric/f$a;-><init>(Landroidx/biometric/f;)V

    .line 8
    .line 9
    .line 10
    iput-object v0, p0, Landroidx/biometric/f;->e:Landroidx/biometric/BiometricPrompt$a;

    .line 11
    .line 12
    :cond_0
    iget-object p0, p0, Landroidx/biometric/f;->e:Landroidx/biometric/BiometricPrompt$a;

    .line 13
    .line 14
    return-object p0
.end method

.method n()Ljava/util/concurrent/Executor;
    .locals 0

    .line 1
    iget-object p0, p0, Landroidx/biometric/f;->d:Ljava/util/concurrent/Executor;

    .line 2
    .line 3
    if-eqz p0, :cond_0

    .line 4
    .line 5
    return-object p0

    .line 6
    :cond_0
    new-instance p0, Landroidx/biometric/f$c;

    .line 7
    .line 8
    invoke-direct {p0}, Landroidx/biometric/f$c;-><init>()V

    .line 9
    .line 10
    .line 11
    return-object p0
.end method

.method o()Landroidx/biometric/BiometricPrompt$c;
    .locals 0

    .line 1
    iget-object p0, p0, Landroidx/biometric/f;->g:Landroidx/biometric/BiometricPrompt$c;

    .line 2
    .line 3
    return-object p0
.end method

.method p()Ljava/lang/CharSequence;
    .locals 0

    .line 1
    iget-object p0, p0, Landroidx/biometric/f;->f:Landroidx/biometric/BiometricPrompt$d;

    .line 2
    .line 3
    if-eqz p0, :cond_0

    .line 4
    .line 5
    invoke-virtual {p0}, Landroidx/biometric/BiometricPrompt$d;->b()Ljava/lang/CharSequence;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    return-object p0

    .line 10
    :cond_0
    const/4 p0, 0x0

    .line 11
    return-object p0
.end method

.method q()Landroidx/lifecycle/LiveData;
    .locals 1

    .line 1
    iget-object v0, p0, Landroidx/biometric/f;->A:Landroidx/lifecycle/s;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    new-instance v0, Landroidx/lifecycle/s;

    .line 6
    .line 7
    invoke-direct {v0}, Landroidx/lifecycle/s;-><init>()V

    .line 8
    .line 9
    .line 10
    iput-object v0, p0, Landroidx/biometric/f;->A:Landroidx/lifecycle/s;

    .line 11
    .line 12
    :cond_0
    iget-object p0, p0, Landroidx/biometric/f;->A:Landroidx/lifecycle/s;

    .line 13
    .line 14
    return-object p0
.end method

.method r()I
    .locals 0

    .line 1
    iget p0, p0, Landroidx/biometric/f;->y:I

    .line 2
    .line 3
    return p0
.end method

.method s()Landroidx/lifecycle/LiveData;
    .locals 1

    .line 1
    iget-object v0, p0, Landroidx/biometric/f;->z:Landroidx/lifecycle/s;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    new-instance v0, Landroidx/lifecycle/s;

    .line 6
    .line 7
    invoke-direct {v0}, Landroidx/lifecycle/s;-><init>()V

    .line 8
    .line 9
    .line 10
    iput-object v0, p0, Landroidx/biometric/f;->z:Landroidx/lifecycle/s;

    .line 11
    .line 12
    :cond_0
    iget-object p0, p0, Landroidx/biometric/f;->z:Landroidx/lifecycle/s;

    .line 13
    .line 14
    return-object p0
.end method

.method t()I
    .locals 1

    .line 1
    invoke-virtual {p0}, Landroidx/biometric/f;->f()I

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    invoke-static {p0}, Landroidx/biometric/b;->d(I)Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    invoke-static {p0}, Landroidx/biometric/b;->c(I)Z

    .line 12
    .line 13
    .line 14
    move-result p0

    .line 15
    if-nez p0, :cond_0

    .line 16
    .line 17
    const/4 p0, 0x2

    .line 18
    return p0

    .line 19
    :cond_0
    const/4 p0, -0x1

    .line 20
    return p0
.end method

.method u()Landroid/content/DialogInterface$OnClickListener;
    .locals 1

    .line 1
    iget-object v0, p0, Landroidx/biometric/f;->j:Landroid/content/DialogInterface$OnClickListener;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    new-instance v0, Landroidx/biometric/f$d;

    .line 6
    .line 7
    invoke-direct {v0, p0}, Landroidx/biometric/f$d;-><init>(Landroidx/biometric/f;)V

    .line 8
    .line 9
    .line 10
    iput-object v0, p0, Landroidx/biometric/f;->j:Landroid/content/DialogInterface$OnClickListener;

    .line 11
    .line 12
    :cond_0
    iget-object p0, p0, Landroidx/biometric/f;->j:Landroid/content/DialogInterface$OnClickListener;

    .line 13
    .line 14
    return-object p0
.end method

.method v()Ljava/lang/CharSequence;
    .locals 1

    .line 1
    iget-object v0, p0, Landroidx/biometric/f;->k:Ljava/lang/CharSequence;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    return-object v0

    .line 6
    :cond_0
    iget-object p0, p0, Landroidx/biometric/f;->f:Landroidx/biometric/BiometricPrompt$d;

    .line 7
    .line 8
    if-eqz p0, :cond_1

    .line 9
    .line 10
    invoke-virtual {p0}, Landroidx/biometric/BiometricPrompt$d;->c()Ljava/lang/CharSequence;

    .line 11
    .line 12
    .line 13
    move-result-object p0

    .line 14
    return-object p0

    .line 15
    :cond_1
    const/4 p0, 0x0

    .line 16
    return-object p0
.end method

.method w()Ljava/lang/CharSequence;
    .locals 0

    .line 1
    iget-object p0, p0, Landroidx/biometric/f;->f:Landroidx/biometric/BiometricPrompt$d;

    .line 2
    .line 3
    if-eqz p0, :cond_0

    .line 4
    .line 5
    invoke-virtual {p0}, Landroidx/biometric/BiometricPrompt$d;->d()Ljava/lang/CharSequence;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    return-object p0

    .line 10
    :cond_0
    const/4 p0, 0x0

    .line 11
    return-object p0
.end method

.method x()Ljava/lang/CharSequence;
    .locals 0

    .line 1
    iget-object p0, p0, Landroidx/biometric/f;->f:Landroidx/biometric/BiometricPrompt$d;

    .line 2
    .line 3
    if-eqz p0, :cond_0

    .line 4
    .line 5
    invoke-virtual {p0}, Landroidx/biometric/BiometricPrompt$d;->e()Ljava/lang/CharSequence;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    return-object p0

    .line 10
    :cond_0
    const/4 p0, 0x0

    .line 11
    return-object p0
.end method

.method y()Landroidx/lifecycle/LiveData;
    .locals 1

    .line 1
    iget-object v0, p0, Landroidx/biometric/f;->u:Landroidx/lifecycle/s;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    new-instance v0, Landroidx/lifecycle/s;

    .line 6
    .line 7
    invoke-direct {v0}, Landroidx/lifecycle/s;-><init>()V

    .line 8
    .line 9
    .line 10
    iput-object v0, p0, Landroidx/biometric/f;->u:Landroidx/lifecycle/s;

    .line 11
    .line 12
    :cond_0
    iget-object p0, p0, Landroidx/biometric/f;->u:Landroidx/lifecycle/s;

    .line 13
    .line 14
    return-object p0
.end method

.method z()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Landroidx/biometric/f;->n:Z

    .line 2
    .line 3
    return p0
.end method
