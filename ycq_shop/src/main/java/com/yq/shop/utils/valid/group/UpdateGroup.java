package com.yq.shop.utils.valid.group;

import javax.validation.GroupSequence;

@GroupSequence(value = {
        UpdateGroup.ValidateSequence.Validate1.class,
        UpdateGroup.ValidateSequence.Validate2.class,
        UpdateGroup.ValidateSequence.Validate3.class,
        UpdateGroup.ValidateSequence.Validate4.class,
        UpdateGroup.ValidateSequence.Default.class,
})
public interface UpdateGroup {
    /**
     * 校验顺序
     * <p>检验类别：
     *     com.yq.shop.controller.DepartmentController - updateUserDepartment(UserDepartment userDepartment)
     *     com.yq.shop.controller.TaskController#updateTask(java.lang.String, com.yq.shop.pojo.Task)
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
     *<p>检验类别：
     *      com.yq.shop.controller.DepartmentController - updateUserPosition(UserDepartment u)
     *      com.yq.shop.controller.TaskController#updateEventSetting(java.lang.String, com.yq.shop.pojo.Task)
     *</p>
     */
    @GroupSequence(value = {
            UpdateGroup.infoValid1.Sequence.Validate1.class,
            UpdateGroup.infoValid1.Sequence.Validate2.class,
            UpdateGroup.infoValid1.Sequence.Validate3.class,
            UpdateGroup.infoValid1.Sequence.Validate4.class,
            UpdateGroup.infoValid1.Sequence.Validate5.class,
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

            interface Validate5 {
            }

        }
    }

    /**
     *
     */
    @GroupSequence(value = {
            UpdateGroup.infoValid2.Sequence.Validate1.class,
            UpdateGroup.infoValid2.Sequence.Validate2.class,
            UpdateGroup.infoValid2.Sequence.Validate3.class,
            UpdateGroup.infoValid2.Sequence.Validate4.class,
            UpdateGroup.infoValid2.Sequence.Validate5.class,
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

            interface Validate5 {
            }

        }
    }

    /**
     *
     */
    @GroupSequence(value = {
            UpdateGroup.infoValid3.Sequence.Validate1.class,
            UpdateGroup.infoValid3.Sequence.Validate2.class,
            UpdateGroup.infoValid3.Sequence.Validate3.class,
            UpdateGroup.infoValid3.Sequence.Validate4.class,
            UpdateGroup.infoValid3.Sequence.Validate5.class,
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

            interface Validate5 {
            }
        }
    }

    /**
     *
     */
    @GroupSequence(value = {
            UpdateGroup.infoValid4.Sequence.Validate1.class,
            UpdateGroup.infoValid4.Sequence.Validate2.class,
            UpdateGroup.infoValid4.Sequence.Validate3.class,
            UpdateGroup.infoValid4.Sequence.Validate4.class,
            UpdateGroup.infoValid4.Sequence.Validate5.class,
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

            interface Validate5 {
            }
        }
    }

    /**
     *
     */
    @GroupSequence(value = {
            UpdateGroup.infoValid5.Sequence.Validate1.class,
            UpdateGroup.infoValid5.Sequence.Validate2.class,
            UpdateGroup.infoValid5.Sequence.Validate3.class,
            UpdateGroup.infoValid5.Sequence.Validate4.class,
            UpdateGroup.infoValid5.Sequence.Validate5.class,
    })
    interface infoValid5 {
        interface Sequence {
            interface Validate1 {
            }

            interface Validate2 {
            }

            interface Validate3 {
            }
            interface Validate4 {
            }
            interface Validate5 {
            }
        }
    }


}
