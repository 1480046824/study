package com.yq.shop.utils.valid.group;

import javax.validation.GroupSequence;

@GroupSequence(value = {
        AddGroup.ValidateSequence.Validate1.class,
        AddGroup.ValidateSequence.Validate2.class,
        AddGroup.ValidateSequence.Validate3.class,
        AddGroup.ValidateSequence.Validate4.class,
        AddGroup.ValidateSequence.Default.class,})
public interface AddGroup {
    /**
     * 校验顺序
     * <p>检验类别：
     * com.yq.shop.controller.DepartmentController - addDepartment(DepartmentDto d)
     * com.yq.shop.controller.DepartmentController - addUserDepartment(UserDepartment u)
     * com.yq.shop.controller.TaskController - addTask(List<Task> t)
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
            AddGroup.infoValid1.Sequence.Validate1.class,
            AddGroup.infoValid1.Sequence.Validate2.class,
            AddGroup.infoValid1.Sequence.Validate3.class,
            AddGroup.infoValid1.Sequence.Validate4.class,
            AddGroup.infoValid1.Sequence.Default.class,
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
            AddGroup.infoValid2.Sequence.Validate1.class,
            AddGroup.infoValid2.Sequence.Validate2.class,
            AddGroup.infoValid2.Sequence.Validate3.class,
            AddGroup.infoValid2.Sequence.Validate4.class,
            AddGroup.infoValid2.Sequence.Default.class,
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
            AddGroup.infoValid3.Sequence.Validate1.class,
            AddGroup.infoValid3.Sequence.Validate2.class,
            AddGroup.infoValid3.Sequence.Validate3.class,
            AddGroup.infoValid3.Sequence.Validate4.class,
            AddGroup.infoValid3.Sequence.Default.class,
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
            AddGroup.infoValid4.Sequence.Validate1.class,
            AddGroup.infoValid4.Sequence.Validate2.class,
            AddGroup.infoValid4.Sequence.Validate3.class,
            AddGroup.infoValid4.Sequence.Validate4.class,
            AddGroup.infoValid4.Sequence.Default.class,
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
