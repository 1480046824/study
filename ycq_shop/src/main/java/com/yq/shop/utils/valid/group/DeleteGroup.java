package com.yq.shop.utils.valid.group;

import javax.validation.GroupSequence;

@GroupSequence(value = {
        DeleteGroup.ValidateSequence.Validate1.class,
        DeleteGroup.ValidateSequence.Validate2.class,
        DeleteGroup.ValidateSequence.Validate3.class,
        DeleteGroup.ValidateSequence.Validate4.class,
        DeleteGroup.ValidateSequence.Default.class,})
public interface DeleteGroup {
    /**
     * 校验顺序
     * <p>检验类别：
     *     com.yq.shop.controller.DepartmentController - deleteDepartment(DepartmentDto d)
     * </p>
     */
    interface ValidateSequence {
        interface Validate1 {
        }

        interface Validate2 {
        }

        interface Validate3 {
        }

        interface Validate4 {
        }

        interface Default {
        }
    }

    /**
     *
     */
    @GroupSequence(value = {
            DeleteGroup.infoValid1.Sequence.Validate1.class,
            DeleteGroup.infoValid1.Sequence.Validate2.class,
            DeleteGroup.infoValid1.Sequence.Validate3.class,
            DeleteGroup.infoValid1.Sequence.Validate4.class,
            DeleteGroup.infoValid1.Sequence.Default.class,
    })
    interface infoValid1 {
        interface Sequence {
            interface Validate1 {
            }

            interface Validate2 {
            }

            interface Validate3 {
            }

            interface Validate4 {
            }

            interface Default {
            }
        }
    }

    /**
     *
     */
    @GroupSequence(value = {
            DeleteGroup.infoValid2.Sequence.Validate1.class,
            DeleteGroup.infoValid2.Sequence.Validate2.class,
            DeleteGroup.infoValid2.Sequence.Validate3.class,
            DeleteGroup.infoValid2.Sequence.Validate4.class,
            DeleteGroup.infoValid2.Sequence.Default.class,
    })
    interface infoValid2 {
        interface Sequence {
            interface Validate1 {
            }

            interface Validate2 {
            }

            interface Validate3 {
            }

            interface Validate4 {
            }

            interface Default {
            }
        }
    }

    /**
     *
     */
    @GroupSequence(value = {
            DeleteGroup.infoValid3.Sequence.Validate1.class,
            DeleteGroup.infoValid3.Sequence.Validate2.class,
            DeleteGroup.infoValid3.Sequence.Validate3.class,
            DeleteGroup.infoValid3.Sequence.Validate4.class,
            DeleteGroup.infoValid3.Sequence.Default.class,
    })
    interface infoValid3 {
        interface Sequence {
            interface Validate1 {
            }

            interface Validate2 {
            }

            interface Validate3 {
            }

            interface Validate4 {
            }

            interface Default {
            }
        }
    }

    /**
     *
     */
    @GroupSequence(value = {
            DeleteGroup.infoValid4.Sequence.Validate1.class,
            DeleteGroup.infoValid4.Sequence.Validate2.class,
            DeleteGroup.infoValid4.Sequence.Validate3.class,
            DeleteGroup.infoValid4.Sequence.Validate4.class,
            DeleteGroup.infoValid4.Sequence.Default.class,
    })
    interface infoValid4 {
        interface Sequence {
            interface Validate1 {
            }

            interface Validate2 {
            }

            interface Validate3 {
            }

            interface Validate4 {
            }

            interface Default {
            }
        }
    }
}
