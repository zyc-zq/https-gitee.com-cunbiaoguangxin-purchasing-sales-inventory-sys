<template>
	<el-popover class="nodTree" ref="nodTreeRef">
		<template #reference>
			<el-input v-model="label" :placeholder="placeholder" @keydown="inputEvent" readonly>
				<template #suffix>
					<i
            :class="['el-input__icon',label!=''?'el-icon-circle-close':'el-icon-arrow-down']"
            @click.stop="delModel"
          ></i>
				</template>
			</el-input>
		</template>
		<el-tree
			ref="treeRef"
			@check="setTree"
			@node-click="setTree"
			:data="treeData"
			:props="treeProps"
			:node-key="treeKey"
			:current-node-key="checked"
			:show-checkbox="checkbox"
			:check-strictly="checkStrictly"
			:default-checked-keys="checkeds"
			:default-expanded-keys="expanded"
			:highlight-current="true"
		></el-tree>
		
	</el-popover>
</template>

<script setup lang="ts">
import { ref, computed, watch, onMounted, getCurrentInstance, nextTick } from 'vue'

const props = defineProps({
	value: {
		required: true
	},
	treeData: {
		required: true,
		type: Array
	},
	treeKey: {
		default: 'id'
	},
	treeProps: {
		default: () => {
			return { label: 'name', children: 'sub' }
		}
	},
	placeholder: {
		default: "请点击选择数据"
	},
	checkStrictly: {
		default: false
	}
})

const emit = defineEmits(['input'])

const instance = getCurrentInstance()
const nodTreeRef = ref(null)
const treeRef = ref(null)

const label = ref('')
const checked = ref(null)
const checkeds = ref([])
const expanded = ref([])
const checkbox = ref(false)

// 获取全局属性
const $lib = instance?.appContext.config.globalProperties.$lib

// 扁平化数据
const flatTree = computed(() => {
	let flat = $lib?.flatten(props.treeData) || []
	return flat
})

// 初始化
const init = () => {
	if (props.value != null) {
		//数据模式
		if (Array.isArray(props.value)) {
			checkbox.value = true
			checkeds.value = props.value
		} else {
			checkbox.value = false
			checked.value = props.value
		}
		//设置展开项
		const items = checkbox.value ? checkeds.value : [checked.value]
		for (let item of items) {
			// 使用不同的变量名，避免与循环变量冲突
			const foundItem = flatTree.value.find(obj => obj.id == item) //匹配数据
			if (foundItem != undefined && foundItem.hasOwnProperty('pid')) {
				expanded.value.push(foundItem.pid)
			}
		}
	}
}

// 设置文本信息
const setInput = () => {
	let text = []
	const items = checkbox.value ? checkeds.value : [checked.value]
	for (let item of items) {
		// 使用不同的变量名
		const foundItem = flatTree.value.find(obj => obj.id == item) //匹配数据
		if (foundItem != undefined) {
			text.push(foundItem.name)
		}
	}
	label.value = text.join(',') //赋值数据
}

// 设置树数据
const setTree = (data) => {
	if (checkbox.value) {
		checkeds.value = treeRef.value.getCheckedKeys()
		emit('input', checkeds.value)
	} else {
		checked.value = data.id
		emit('input', checked.value)
		nodTreeRef.value.showPopper = false
	}
}

// 删除绑定数据
const delModel = () => {
	label.value = ''
	if (checkbox.value) {
		checkeds.value = []
		treeRef.value.setCheckedKeys([])
	} else {
		checked.value = null
		treeRef.value.setCurrentKey(null)
	}
	emit('input', checkbox.value ? [] : null)
	nodTreeRef.value.showPopper = false
}

// 输入框-键盘事件
const inputEvent = (e) => {
	//ESC优化
	if (nodTreeRef.value.showPopper && e.keyCode == 27) {
		e.stopPropagation()
	}
}

// 监听 value 变化
watch(() => props.value, (val) => {
	if (checkbox.value) {
		if ($lib?.comparison(val, checkeds.value)) {
			checkeds.value = val
			treeRef.value?.setCheckedKeys(val, true)
		}
	} else {
		if (val != checked.value) {
			checked.value = val
			treeRef.value?.setCurrentKey(val)
		}
	}
}, { deep: true })

// 监听 checked 变化
watch(checked, () => {
	setInput()
})

// 监听 checkeds 变化
watch(checkeds, () => {
	setInput()
}, { deep: true })

// 监听 treeData 变化，确保数据准备好后再初始化
watch(() => props.treeData, () => {
	nextTick(() => {
		init()
		setInput()
	})
}, { deep: true })

onMounted(() => {
	// 使用 nextTick 确保所有计算属性都已初始化
	nextTick(() => {
		init()
		setInput()
	})
})
</script>

<style scoped>
.nodTree{
  display: inline-block;
}
:deep(.el-tree) {
  width: 193px !important;
}
</style>
